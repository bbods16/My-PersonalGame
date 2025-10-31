package app.tests;
import static app.tests.TestTask1.EPSILON;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map.Entry;

import app.gameengine.Level;
import app.gameengine.model.datastructures.LinkedListNode;
import org.junit.Test;

import app.gameengine.model.gameobjects.Player;
import app.gameengine.model.physics.Hitbox;
import app.gameengine.model.physics.PhysicsEngine;
import app.gameengine.model.physics.Vector2D;
import app.games.commonobjects.Wall;
import app.games.topdownobjects.Demon;
import javafx.util.Pair;
public class TestUtils {
    public static void comparePlayers(Player p1, Player p2) {
        assertEquals(p1.getMaxHP(), p2.getMaxHP());
        assertEquals(p1.getHP(), p2.getHP());
        assertTrue(p1.isOnGround() == p2.isOnGround());
        assertEquals(p1.getVelocity().getX(), p2.getVelocity().getX(),EPSILON);
        assertEquals(p1.getVelocity().getY(), p2.getVelocity().getY(),EPSILON);
        assertEquals(p1.getOrientation().getX(), p2.getOrientation().getX(),EPSILON);
        assertEquals(p1.getOrientation().getY(), p2.getOrientation().getY(),EPSILON);
        assertEquals(p1.getLocation().getX(),p2.getLocation().getX(),EPSILON);
        assertEquals(p1.getLocation().getY(),p2.getLocation().getY(),EPSILON);
    }
    public static void compareListsOfLevels(LinkedListNode<Level> list1, LinkedListNode<Level> list2) {
        LinkedListNode<Level> runner1 = list1;
        LinkedListNode<Level> runner2 = list2;

        // Iterate through both lists simultaneously
        while (runner1 != null && runner2 != null) {
            // Assert that the names of the levels at the current position are the same
            assertEquals(
                    runner1.getValue().getName(),
                    runner2.getValue().getName(),
                    "Lists differ at level: " + runner1.getValue().getName()
            );

            // Move to the next nodes
            runner1 = runner1.getNext();
            runner2 = runner2.getNext();
        }

        // After the loop, both runners should be null.
        // If one is not null, it means one list was longer than the other.
    }
}

