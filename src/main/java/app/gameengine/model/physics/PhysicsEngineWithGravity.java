package app.gameengine.model.physics;

import java.util.ArrayList;

import app.gameengine.Level;
import app.gameengine.model.gameobjects.DynamicGameObject;
import app.gameengine.model.gameobjects.StaticGameObject;
import javafx.util.Pair;

/**
 * Physics engine that applies downward acceleration.
 * <p>
 * This physics engine does mostly the same as its parent, but applies
 * additional downward (+y) acceleration at each update. It also uses a
 * different processing strategy to ensure that collisions are handled
 * optimally.
 *
 * @see PhysicsEngine
 */
public class PhysicsEngineWithGravity extends PhysicsEngine {
    double gravity;
    private static double DEFAULT_GRAVITY = 40;

    public PhysicsEngineWithGravity() {
        this(DEFAULT_GRAVITY);
    }

    public PhysicsEngineWithGravity(double gravity) {
        super();
        this.gravity = gravity;
    }

    public double getGravity() {
        return gravity;
    }

    public void setGravity(double gravity) {
        this.gravity = gravity;
    }
    public static double getY_Velo_final(DynamicGameObject object, double gravity){
        //V_f^2 = v_0^2 +2ah
        if(!object.isOnGround()) {
            double h = object.getLocation().getY();
            double a = gravity;
            double val = 2.0 * a * h;
            double velo = Math.sqrt(val);
            return velo;
        }
        return 0.0;
    }

    public static double calcTime(DynamicGameObject object,double gravity){
        if(!object.isOnGround()){
            /*
             velocity
             --------   == change in time
             gravity
              */
            double h = object.getLocation().getY();
            double t_2 = h/(0.5 * gravity);
            double t = Math.sqrt(t_2);

            return t;






        }


        return 0.0;
    }
    @Override
    public void updateObject(double dt, DynamicGameObject object){

        if(!object.isPlayer() && !object.isOnGround()){
             double y_velo = object.getVelocity().getY();
             /*
             velocity
             --------   == change in time
             gravity
              */
            double deltaV = this.gravity * dt;
            object.setVelocity(
                    object.getVelocity().getX(),
                    object.getVelocity().getY() + deltaV
            );
            super.updateObject(dt, object);




        }

        //apply gravity to the passed in object, according to the time passed


        //isOnGround method to determine if so, for the DynamicGameObject


        //add the change in velocity from gravity to the DynamicGameObject's y-velocity
        // note that change in
        // velocity is equal to [acceleration from] gravity times the change in time)
        // (note also that the positive y direction is down)


        //after applying gravity call the super method from physics engine
        // if the object is a player DO NOT APPLY gravity



    }

    @Override
    public void processAllCollisions(Level level) {
        ArrayList<DynamicGameObject> dynamicObjects = level.getDynamicObjects();
        ArrayList<StaticGameObject> staticObjects = level.getStaticObjects();

        for (int i = 0; i < dynamicObjects.size(); i++) {
            DynamicGameObject object1 = dynamicObjects.get(i);
            // Detect initial static object collisions
            ArrayList<Pair<StaticGameObject, Double>> staticCollisions = new ArrayList<>();
            for (StaticGameObject object2 : staticObjects) {
                double overlap = getOverlap(object1.getHitbox(), object2.getHitbox());
                if (overlap > 0) {
                    staticCollisions.add(new Pair<>(object2, overlap));
                }
            }
            // Process static object collisions in order of distance
            staticCollisions.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
            for (int j = 0; j < staticCollisions.size(); j++) {
                StaticGameObject staticObject = staticCollisions.get(j).getKey();
                if (detectCollision(object1.getHitbox(), staticObject.getHitbox())) {
                    staticObject.collideWithDynamicObject(object1);
                    object1.collideWithStaticObject(staticObject);
                }
            }
            // Detect initial dynamic object collisions
            ArrayList<Pair<DynamicGameObject, Double>> dynamicCollisions = new ArrayList<>();
            for (int j = i + 1; j < dynamicObjects.size(); j++) {
                DynamicGameObject object2 = dynamicObjects.get(j);
                double overlap = getOverlap(object1.getHitbox(), object2.getHitbox());
                if (overlap > 0) {
                    dynamicCollisions.add(new Pair<>(object2, overlap));
                }
            }
            // Process dynamic object collisions in order of distance
            dynamicCollisions.sort((a, b) -> Double.compare(a.getValue(), b.getValue()));
            for (int j = 0; j < dynamicCollisions.size(); j++) {
                DynamicGameObject object2 = dynamicCollisions.get(j).getKey();
                if (detectCollision(object1.getHitbox(), object2.getHitbox())) {
                    object1.collideWithDynamicObject(object2);
                    object2.collideWithDynamicObject(object1);
                }
            }
        }
    }

}
