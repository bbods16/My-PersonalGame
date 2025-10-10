package app.games.commonobjects;

import app.display.common.SpriteLocation;
import app.gameengine.model.gameobjects.DynamicGameObject;
import app.gameengine.model.gameobjects.StaticGameObject;
import app.gameengine.model.physics.Hitbox;
import app.gameengine.model.physics.Vector2D;

import java.util.ArrayList;
import java.util.Vector;

import static app.gameengine.model.physics.PhysicsEngine.dist;
import static app.gameengine.model.physics.PhysicsEngine.getCorners;

/**
 * A {@code StaticGameObject} that prevents collision by moving any
 * {@code DynamicGameObject}s that collide with it.
 */
public class Wall extends StaticGameObject {

    public Wall(double x, double y) {
        super(x, y);
        this.spriteSheetFilename = "MiniWorldSprites/Ground/Cliff.png";
        this.defaultSpriteLocation = new SpriteLocation(3, 0);
    }


    public static boolean small(double val1, double val2){

        if(val1 < val2){
            return true;
        }


        return false;
    }
    @Override
    public void collideWithDynamicObject(DynamicGameObject otherObject) {
        Hitbox wallHitbox = this.getHitbox();
        Hitbox otherHitbox = otherObject.getHitbox();

        double wallLeft = wallHitbox.getLocation().getX() + wallHitbox.getOffset().getX();
        double wallRight = wallLeft + wallHitbox.getDimensions().getX();
        double wallTop = wallHitbox.getLocation().getY() + wallHitbox.getOffset().getY();
        double wallBottom = wallTop + wallHitbox.getDimensions().getY();

        double otherLeft = otherHitbox.getLocation().getX() + otherHitbox.getOffset().getX();
        double otherRight = otherLeft + otherHitbox.getDimensions().getX();
        double otherTop = otherHitbox.getLocation().getY() + otherHitbox.getOffset().getY();
        double otherBottom = otherTop + otherHitbox.getDimensions().getY();

        double xOverlap = Math.min(wallRight, otherRight) - Math.max(wallLeft, otherLeft);
        double yOverlap = Math.min(wallBottom, otherBottom) - Math.max(wallTop, otherTop);

        if (xOverlap <= yOverlap) {
            double wallCenterX = wallLeft + wallHitbox.getDimensions().getX() / 2.0;
            double otherCenterX = otherLeft + otherHitbox.getDimensions().getX() / 2.0;

            if (otherCenterX <= wallCenterX) {
                double newX = wallLeft - otherHitbox.getOffset().getX() - otherHitbox.getDimensions().getX();
                otherObject.getLocation().setX(newX);
            } else {
                double newX = wallRight - otherHitbox.getOffset().getX();
                otherObject.getLocation().setX(newX);
            }
            otherObject.getVelocity().setX(0);

        } else {
            double wallCenterY = wallTop + wallHitbox.getDimensions().getY() / 2.0;
            double otherCenterY = otherTop + otherHitbox.getDimensions().getY() / 2.0;

            if (otherCenterY <= wallCenterY) {
                double newY = wallTop - otherHitbox.getOffset().getY() - otherHitbox.getDimensions().getY();
                otherObject.getLocation().setY(newY);
            } else {
                double newY = wallBottom - otherHitbox.getOffset().getY();
                otherObject.getLocation().setY(newY);
            }
            otherObject.getVelocity().setY(0);
        }
    }

}
