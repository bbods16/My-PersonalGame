package app.gameengine.model.physics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;

import app.gameengine.Level;
import app.gameengine.model.gameobjects.DynamicGameObject;
import app.gameengine.model.gameobjects.StaticGameObject;

import static app.gameengine.model.physics.Vector2D.sub;

/**
 * Physics engine for handling collision detection and resolution within a game.
 * <p>
 * This class is meant to be the used when updating objects to apply physics and
 * object interactions. Whenever objects collide, that should be observed and
 * handled from here.
 *
 * @see Collidable
 * @see DynamicGameObject
 * @see StaticGameObject
 * @see Level
 */
public class PhysicsEngine {

    /**
     * Update the physics for an entire level. This means updating each dynamic
     * object according to its velocity, and handling all collisions within the
     * level.
     *
     * @param dt    the time elapsed since the last update, in seconds
     * @param level the level being updated
     */
    public void updateLevel(double dt, Level level) {
        for (DynamicGameObject gameObject : level.getDynamicObjects()) {
            updateObject(dt, gameObject);
        }
        processAllCollisions(level);
    }

    /**
     * Update a single dynamic object according to its velocity.
     *
     * @param dt     the time elapsed since the last update, in seconds
     * @param object the object being updated
     */
    public void updateObject(double dt, DynamicGameObject object) {
        //position change = velocity * (change in time)
        Vector2D velocity = object.getVelocity();
        double x = velocity.getX();
        double y = velocity.getY();
        Vector2D location_orig = object.getLocation();
        x = x * dt;
        y = y * dt;
        object.setLocation(object.getLocation().getX() + x, object.getLocation().getY() + y);


    }

    /**
     * Detect whether a collision between two hitboxes has occurred. A collision is
     * defined as the two hitboxes having an overlapping distance of strictly
     * greater than 0.
     *
     * @param hitbox1 the first hitbox
     * @param hitbox2 the second hitbox
     * @return {@code true} if a collision is occurring, {@code false} otherwise
     */
    public boolean detectCollision(Hitbox hitbox1, Hitbox hitbox2) {
        double val = getOverlap(hitbox1, hitbox2);
        if (val == 0.0) {
            return false;
        } else {

            return true;
        }
    }

    /**
     * Returns the minimum overlapping distance of two hitboxes. If the hitboxes are
     * colliding, this distance should be greater than 0. Otherwise, they are not
     * colliding.
     *
     * @param hitbox1 the first hitbox
     * @param hitbox2 the second hitbox
     * @return the minimum overlapping distance
     */
    public static ArrayList<Vector2D> getCorners(Hitbox h1) {
        Vector2D lengths = h1.getDimensions();
        Vector2D TL = h1.getLocation();
        Vector2D BR = sub(TL, lengths);
        return new ArrayList<Vector2D>(List.of(
                TL,
                BR

        ));

    }

    public static double dist(ArrayList<Vector2D> l1, ArrayList<Vector2D> l2) {
        //minimum x values
        //max x values
        double horiz = (Math.min(l1.get(1).getX(), l2.get(1).getX())) - Math.max(l1.get(0).getX(), l2.get(0).getX());
        double vert = (Math.min(l1.get(1).getY(), l2.get(1).getY())) - Math.max(l1.get(0).getY(), l2.get(0).getY());
        return Math.min(horiz, vert);


    }

    private boolean isContained(Hitbox inner, Hitbox outer) {
        double innerLeft = inner.getLocation().getX();
        double innerRight = innerLeft + inner.getDimensions().getX();
        double innerTop = inner.getLocation().getY();
        double innerBottom = innerTop + inner.getDimensions().getY();

        double outerLeft = outer.getLocation().getX();
        double outerRight = outerLeft + outer.getDimensions().getX();
        double outerTop = outer.getLocation().getY();
        double outerBottom = outerTop + outer.getDimensions().getY();

        return innerLeft >= outerLeft && innerRight <= outerRight &&
                innerTop >= outerTop && innerBottom <= outerBottom;
    }

    public double getOverlap(Hitbox hitbox1, Hitbox hitbox2) {
        double x1a = hitbox1.getLocation().getX();
        double y1a = hitbox1.getLocation().getY();
        double x1b = x1a + hitbox1.getDimensions().getX();
        double y1b = y1a + hitbox1.getDimensions().getY();

        // Get the top-left (min) and bottom-right (max) coordinates for hitbox2
        double x2a = hitbox2.getLocation().getX();
        double y2a = hitbox2.getLocation().getY();
        double x2b = x2a + hitbox2.getDimensions().getX();
        double y2b = y2a + hitbox2.getDimensions().getY();

        // Calculate the two potential x-distances and find the minimum
        double xDist1 = x1b - x2a;
        double xDist2 = x2b - x1a;
        double xOverlap = Math.min(xDist1, xDist2);

        // Calculate the two potential y-distances and find the minimum
        double yDist1 = y1b - y2a;
        double yDist2 = y2b - y1a;
        double yOverlap = Math.min(yDist1, yDist2);

        // The final overlap is the minimum of the x and y overlaps.
        // Use Math.max with 0.0 to handle cases with no overlap.
        return Math.max(0.0, Math.min(xOverlap, yOverlap));
    }
    /**
     * Process all collisions within a level. This means that for each dynamic
     * object, detect which other dynamic or static objects it is colliding with,
     * and defer collision behavior to the respective objects.
     *
     * @param level the level being updated
     */
    public void processAllCollisions(Level level) {
        ArrayList<DynamicGameObject> dynamicObjects = level.getDynamicObjects();
        ArrayList<StaticGameObject> staticObjects = level.getStaticObjects();

        for (int i = 0; i < dynamicObjects.size(); i++) {
            DynamicGameObject object1 = dynamicObjects.get(i);
            for (int j = i + 1; j < dynamicObjects.size(); j++) {
                DynamicGameObject object2 = dynamicObjects.get(j);
                if (detectCollision(object1.getHitbox(), object2.getHitbox())) {
                    object1.collideWithDynamicObject(object2);
                    object2.collideWithDynamicObject(object1);
                }
            }
            for (int j = 0; j < staticObjects.size(); j++) {
                StaticGameObject staticObject = staticObjects.get(j);
                if (detectCollision(object1.getHitbox(), staticObject.getHitbox())) {
                    staticObject.collideWithDynamicObject(object1);
                    object1.collideWithStaticObject(staticObject);
                }
            }
        }
    }

}
