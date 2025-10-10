package app.tests;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map.Entry;

import org.junit.Test;

import app.gameengine.model.gameobjects.Player;
import app.gameengine.model.physics.Hitbox;
import app.gameengine.model.physics.PhysicsEngine;
import app.gameengine.model.physics.Vector2D;
import app.games.commonobjects.Wall;
import app.games.topdownobjects.Demon;
import javafx.util.Pair;

import static org.junit.Assert.*;

public class TestTask1 {

    //<editor-fold desc="Built-In Functions">
    static final double EPSILON = 1e-5;


    @Test
    public void testGetOverlapOnEdges() {
        Hitbox hmid = new Hitbox(new Vector2D(0, 0), new Vector2D(1, 1));
        Hitbox hr = new Hitbox(new Vector2D(1, 0), new Vector2D(1, 1));
        Hitbox hl = new Hitbox(new Vector2D(-1, 0), new Vector2D(1, 1));
        Hitbox hb = new Hitbox(new Vector2D(0, 1), new Vector2D(1, 1));
        Hitbox ht = new Hitbox(new Vector2D(0, -1), new Vector2D(1, 1));

        PhysicsEngine engine = new PhysicsEngine();

        assertTrue(engine.getOverlap(hmid, hr) <= 0);
        assertTrue(engine.getOverlap(hr, hmid) <= 0);
        assertTrue(engine.getOverlap(hmid, hl) <= 0);
        assertTrue(engine.getOverlap(hl, hmid) <= 0);
        assertTrue(engine.getOverlap(hmid, hb) <= 0);
        assertTrue(engine.getOverlap(hb, hmid) <= 0);
        assertTrue(engine.getOverlap(hmid, ht) <= 0);
        assertTrue(engine.getOverlap(ht, hmid) <= 0);

        assertTrue(engine.getOverlap(hr, ht) <= 0);
        assertTrue(engine.getOverlap(ht, hr) <= 0);
        assertTrue(engine.getOverlap(hr, hb) <= 0);
        assertTrue(engine.getOverlap(hb, hr) <= 0);

        assertTrue(engine.getOverlap(hl, ht) <= 0);
        assertTrue(engine.getOverlap(ht, hl) <= 0);
        assertTrue(engine.getOverlap(hl, hb) <= 0);
        assertTrue(engine.getOverlap(hb, hl) <= 0);
    }

    @Test
    public void testGetOverlapWithCompleteOverlap() {
        HashMap<Pair<Hitbox, Hitbox>, Double> testCases = new HashMap<>();
        Hitbox hb1 = new Hitbox(new Vector2D(0.0, 0.0), new Vector2D(1.0, 1.0));
        Hitbox hb2 = new Hitbox(new Vector2D(0.0, 0.0), new Vector2D(1.0, 1.0));
        Hitbox hb3 = new Hitbox(new Vector2D(1.0, 3.0), new Vector2D(1.0, 1.0));
        Hitbox hb4 = new Hitbox(new Vector2D(1.0, 3.0), new Vector2D(1.0, 1.0));
        Hitbox hb5 = new Hitbox(new Vector2D(4.0, 2.0), new Vector2D(1.0, 1.0));
        Hitbox hb6 = new Hitbox(new Vector2D(4.0, 2.0), new Vector2D(1.0, 1.0));

        testCases.put(new Pair<Hitbox, Hitbox>(hb1, hb1), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb2, hb2), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb3, hb3), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb5, hb5), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb1, hb2), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb3, hb4), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb5, hb6), 1.0);

        PhysicsEngine engine = new PhysicsEngine();

        for (Pair<Hitbox, Hitbox> hitboxes : testCases.keySet()) {
            String failString = String.format("Collision between hitboxes at %s and %s",
                    hitboxes.getKey().getLocation(), hitboxes.getValue().getLocation());
            assertEquals(failString, testCases.get(hitboxes),
                    engine.getOverlap(hitboxes.getKey(), hitboxes.getValue()), EPSILON);
            assertEquals(failString, testCases.get(hitboxes),
                    engine.getOverlap(hitboxes.getValue(), hitboxes.getKey()), EPSILON);
        }
    }

    @Test
    public void testGetOverlapWithPartialOverlap() {
        HashMap<Pair<Hitbox, Hitbox>, Double> testCases = new HashMap<>();
        Hitbox hb1 = new Hitbox(new Vector2D(0.0, 0.0), new Vector2D(2.0, 2.0));
        Hitbox hb2 = new Hitbox(new Vector2D(1.0, 1.0), new Vector2D(4.0, 4.0));
        Hitbox hb3 = new Hitbox(new Vector2D(0.5, 4.5), new Vector2D(1.0, 1.0));
        Hitbox hb4 = new Hitbox(new Vector2D(4.0, 3.0), new Vector2D(1.0, 1.0));
        Hitbox hb5 = new Hitbox(new Vector2D(4.0, 3.0), new Vector2D(3.0, 3.0));
        Hitbox hb6 = new Hitbox(new Vector2D(3.0, 0.0), new Vector2D(2.0, 2.0));
        Hitbox hb7 = new Hitbox(new Vector2D(2.0, 3.0), new Vector2D(0.5, 0.5));
        Hitbox hb8 = new Hitbox(new Vector2D(3.0, 2.0), new Vector2D(2.0, 3.0));
        Hitbox hb9 = new Hitbox(new Vector2D(1.5, 4.0), new Vector2D(1.0, 1.0));
        Hitbox hb10 = new Hitbox(new Vector2D(1.0, 3.0), new Vector2D(2.0, 2.0));

        testCases.put(new Pair<Hitbox, Hitbox>(hb1, hb1), 2.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb2, hb2), 4.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb3, hb3), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb5, hb5), 3.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb2, hb1), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb2, hb4), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb2, hb6), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb4, hb5), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb5, hb2), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb3, hb2), 0.5);
        testCases.put(new Pair<Hitbox, Hitbox>(hb2, hb7), 1.5);
        testCases.put(new Pair<Hitbox, Hitbox>(hb2, hb8), 2.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb8, hb5), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb9, hb2), 1.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb2, hb10), 2.0);
        testCases.put(new Pair<Hitbox, Hitbox>(hb7, hb10), 0.5);
        testCases.put(new Pair<Hitbox, Hitbox>(hb3, hb10), 0.5);
        testCases.put(new Pair<Hitbox, Hitbox>(hb9, hb10), 1.0);

        PhysicsEngine engine = new PhysicsEngine();

        for (Pair<Hitbox, Hitbox> hitboxes : testCases.keySet()) {
            String failString = String.format("Collision between hitboxes at %s and %s",
                    hitboxes.getKey().getLocation(), hitboxes.getValue().getLocation());
            assertEquals(failString, testCases.get(hitboxes),
                    engine.getOverlap(hitboxes.getKey(), hitboxes.getValue()), EPSILON);
            assertEquals(failString, testCases.get(hitboxes),
                    engine.getOverlap(hitboxes.getValue(), hitboxes.getKey()), EPSILON);
        }
    }

    @Test
    public void testGetOverlapWithNoOverlap() {
        HashMap<Hitbox, Hitbox> testCases = new HashMap<>();
        Hitbox hb1 = new Hitbox(new Vector2D(0.0, 0.0), new Vector2D(2.0, 2.0));
        Hitbox hb3 = new Hitbox(new Vector2D(0.5, 4.5), new Vector2D(1.0, 1.0));
        Hitbox hb4 = new Hitbox(new Vector2D(4.0, 3.0), new Vector2D(1.0, 1.0));
        Hitbox hb5 = new Hitbox(new Vector2D(4.0, 3.0), new Vector2D(3.0, 3.0));
        Hitbox hb6 = new Hitbox(new Vector2D(3.0, 0.0), new Vector2D(2.0, 2.0));

        testCases.put(hb1, hb3);
        testCases.put(hb1, hb4);
        testCases.put(hb1, hb5);
        testCases.put(hb1, hb6);
        testCases.put(hb3, hb4);
        testCases.put(hb3, hb5);
        testCases.put(hb3, hb6);
        testCases.put(hb4, hb6);
        testCases.put(hb5, hb6);

        PhysicsEngine engine = new PhysicsEngine();

        for (Entry<Hitbox, Hitbox> hitboxes : testCases.entrySet()) {
            String failString = String.format("Collision between hitboxes at %s and %s",
                    hitboxes.getKey().getLocation(), hitboxes.getValue().getLocation());
            assertTrue(failString, engine.getOverlap(hitboxes.getKey(), hitboxes.getValue()) <= 0);
            assertTrue(failString, engine.getOverlap(hitboxes.getValue(), hitboxes.getKey()) <= 0);
        }
    }

    @Test
    public void testWallCollisionsSimple() {
        Player player = new Player(0, 0, 10);
        player.getHitbox().setOffset(0.1, 0.1);
        player.getHitbox().setDimensions(0.8, 0.8);
        Wall w1 = new Wall(1, 0);
        w1.getHitbox().setOffset(0, 0);
        w1.getHitbox().setDimensions(1, 1);
        Wall w2 = new Wall(0, 1);
        w2.getHitbox().setOffset(0, 0);
        w2.getHitbox().setDimensions(1, 1);
        Wall w3 = new Wall(-1, 0);
        w3.getHitbox().setOffset(0, 0);
        w3.getHitbox().setDimensions(1, 1);
        Wall w4 = new Wall(0, -1);
        w4.getHitbox().setOffset(0, 0);
        w4.getHitbox().setDimensions(1, 1);

        // Move right
        player.getLocation().setX(0.5);
        player.getLocation().setY(0);
        w1.collideWithDynamicObject(player);
        assertEquals(0.1, player.getLocation().getX(), EPSILON);
        assertEquals(0.0, player.getLocation().getY(), EPSILON);

        // Move down
        player.getLocation().setX(0);
        player.getLocation().setY(0.5);
        w2.collideWithDynamicObject(player);
        assertEquals(0.0, player.getLocation().getX(), EPSILON);
        assertEquals(0.1, player.getLocation().getY(), EPSILON);

        // Move left
        player.getLocation().setX(-0.5);
        player.getLocation().setY(0);
        w3.collideWithDynamicObject(player);
        assertEquals(-0.1, player.getLocation().getX(), EPSILON);
        assertEquals(0.0, player.getLocation().getY(), EPSILON);

        // Move up
        player.getLocation().setX(0);
        player.getLocation().setY(-0.5);
        w4.collideWithDynamicObject(player);
        assertEquals(0.0, player.getLocation().getX(), EPSILON);
        assertEquals(-0.1, player.getLocation().getY(), EPSILON);
    }

    @Test
    public void testWallCollisionsComplex() {
        Player player = new Player(0.0, 0.0, 10);
        player.getHitbox().setOffset(0.1, 0.1);
        player.getHitbox().setDimensions(0.8, 0.8);
        Wall w = new Wall(5, 2);
        w.getHitbox().setOffset(0, 0);
        w.getHitbox().setDimensions(1, 1);

        player.getLocation().setX(4.5);
        player.getLocation().setY(1.2);
        player.getVelocity().setX(1.5);
        player.getVelocity().setY(-2.5);
        w.collideWithDynamicObject(player);
        assertEquals(4.5, player.getLocation().getX(), EPSILON);
        assertEquals(1.1, player.getLocation().getY(), EPSILON);
        assertEquals(1.5, player.getVelocity().getX(), EPSILON);
        assertEquals(0, player.getVelocity().getY(), EPSILON);

        player.getLocation().setX(5.0);
        player.getLocation().setY(1.2);
        player.getVelocity().setX(-142);
        player.getVelocity().setY(0.22);
        w.collideWithDynamicObject(player);
        assertEquals(5.0, player.getLocation().getX(), EPSILON);
        assertEquals(1.1, player.getLocation().getY(), EPSILON);
        assertEquals(-142, player.getVelocity().getX(), EPSILON);
        assertEquals(0, player.getVelocity().getY(), EPSILON);

        player.getLocation().setX(5.5);
        player.getLocation().setY(1.2);
        player.getVelocity().setX(0);
        player.getVelocity().setY(0);
        w.collideWithDynamicObject(player);
        assertEquals(5.5, player.getLocation().getX(), EPSILON);
        assertEquals(1.1, player.getLocation().getY(), EPSILON);
        assertEquals(0, player.getVelocity().getX(), EPSILON);
        assertEquals(0, player.getVelocity().getY(), EPSILON);

        player.getLocation().setX(5.8);
        player.getLocation().setY(1.3);
        player.getVelocity().setX(1);
        player.getVelocity().setY(1);
        w.collideWithDynamicObject(player);
        assertEquals(5.9, player.getLocation().getX(), EPSILON);
        assertEquals(1.3, player.getLocation().getY(), EPSILON);
        assertEquals(0, player.getVelocity().getX(), EPSILON);
        assertEquals(1, player.getVelocity().getY(), EPSILON);

        player.getLocation().setX(5.7);
        player.getLocation().setY(1.5);
        player.getVelocity().setX(1);
        player.getVelocity().setY(1);
        w.collideWithDynamicObject(player);
        assertEquals(5.9, player.getLocation().getX(), EPSILON);
        assertEquals(1.5, player.getLocation().getY(), EPSILON);
        assertEquals(0, player.getVelocity().getX(), EPSILON);
        assertEquals(1, player.getVelocity().getY(), EPSILON);

        player.getLocation().setX(5.7);
        player.getLocation().setY(2.5);
        player.getVelocity().setX(1);
        player.getVelocity().setY(1);
        w.collideWithDynamicObject(player);
        assertEquals(5.9, player.getLocation().getX(), EPSILON);
        assertEquals(2.5, player.getLocation().getY(), EPSILON);
        assertEquals(0, player.getVelocity().getX(), EPSILON);
        assertEquals(1, player.getVelocity().getY(), EPSILON);

        player.getLocation().setX(5.8);
        player.getLocation().setY(2.7);
        player.getVelocity().setX(1);
        player.getVelocity().setY(1);
        w.collideWithDynamicObject(player);
        assertEquals(5.9, player.getLocation().getX(), EPSILON);
        assertEquals(2.7, player.getLocation().getY(), EPSILON);
        assertEquals(0, player.getVelocity().getX(), EPSILON);
        assertEquals(1, player.getVelocity().getY(), EPSILON);

        player.getLocation().setX(5.2);
        player.getLocation().setY(2.8);
        player.getVelocity().setX(1);
        player.getVelocity().setY(1);
        w.collideWithDynamicObject(player);
        assertEquals(5.2, player.getLocation().getX(), EPSILON);
        assertEquals(2.9, player.getLocation().getY(), EPSILON);
        assertEquals(1, player.getVelocity().getX(), EPSILON);
        assertEquals(0, player.getVelocity().getY(), EPSILON);

        player.getLocation().setX(4.4);
        player.getLocation().setY(2.7);
        player.getVelocity().setX(1);
        player.getVelocity().setY(1);
        w.collideWithDynamicObject(player);
        assertEquals(4.4, player.getLocation().getX(), EPSILON);
        assertEquals(2.9, player.getLocation().getY(), EPSILON);
        assertEquals(1, player.getVelocity().getX(), EPSILON);
        assertEquals(0, player.getVelocity().getY(), EPSILON);

        player.getLocation().setX(4.2);
        player.getLocation().setY(2.0);
        player.getVelocity().setX(1);
        player.getVelocity().setY(1);
        w.collideWithDynamicObject(player);
        assertEquals(4.1, player.getLocation().getX(), EPSILON);
        assertEquals(2.0, player.getLocation().getY(), EPSILON);
        assertEquals(0, player.getVelocity().getX(), EPSILON);
        assertEquals(1, player.getVelocity().getY(), EPSILON);

        player.getLocation().setX(4.2);
        player.getLocation().setY(1.5);
        player.getVelocity().setX(1);
        player.getVelocity().setY(1);
        w.collideWithDynamicObject(player);
        assertEquals(4.1, player.getLocation().getX(), EPSILON);
        assertEquals(1.5, player.getLocation().getY(), EPSILON);
        assertEquals(0, player.getVelocity().getX(), EPSILON);
        assertEquals(1, player.getVelocity().getY(), EPSILON);
    }

    @Test
    public void testWallCollisionsCorners() {
        Player player = new Player(0, 0, 10);
        player.getHitbox().setOffset(0.1, 0.1);
        player.getHitbox().setDimensions(0.8, 0.8);
        Wall w = new Wall(2, 5);
        w.getHitbox().setOffset(0, 0);
        w.getHitbox().setDimensions(1, 1);

        // Upper left
        Vector2D shifted = new Vector2D(1.1, 4.1);
        ArrayList<Vector2D> positions = new ArrayList<>(
                Arrays.asList(new Vector2D(1.2, 4.2), new Vector2D(1.5, 4.5), new Vector2D(1.8, 4.8)));
        for (Vector2D pos : positions) {
            player.setLocation(pos.getX(), pos.getY());
            w.collideWithDynamicObject(player);
            String failString = "Collision with Player position of " + pos;
            assertTrue(failString, new Vector2D(pos.getX(), shifted.getY()).equals(player.getLocation())
                    || new Vector2D(shifted.getX(), pos.getY()).equals(player.getLocation()));
        }
        // Upper right
        shifted = new Vector2D(2.9, 4.1);
        positions = new ArrayList<>(
                Arrays.asList(new Vector2D(2.8, 4.2), new Vector2D(2.5, 4.5), new Vector2D(2.2, 4.8)));
        for (Vector2D pos : positions) {
            player.setLocation(pos.getX(), pos.getY());
            w.collideWithDynamicObject(player);
            String failString = "Collision with Player position of " + pos;
            assertTrue(failString, new Vector2D(pos.getX(), shifted.getY()).equals(player.getLocation())
                    || new Vector2D(shifted.getX(), pos.getY()).equals(player.getLocation()));
        }
        // Lower right
        shifted = new Vector2D(2.9, 5.9);
        positions = new ArrayList<>(
                Arrays.asList(new Vector2D(2.8, 5.8), new Vector2D(2.5, 5.5), new Vector2D(2.2, 5.2)));
        for (Vector2D pos : positions) {
            player.setLocation(pos.getX(), pos.getY());
            w.collideWithDynamicObject(player);
            String failString = "Collision with Player position of " + pos;
            assertTrue(failString, new Vector2D(pos.getX(), shifted.getY()).equals(player.getLocation())
                    || new Vector2D(shifted.getX(), pos.getY()).equals(player.getLocation()));
        }
        // Lower left
        shifted = new Vector2D(1.1, 5.9);
        positions = new ArrayList<>(
                Arrays.asList(new Vector2D(1.2, 5.8), new Vector2D(1.5, 5.5), new Vector2D(1.8, 5.2)));
        for (Vector2D pos : positions) {
            player.setLocation(pos.getX(), pos.getY());
            w.collideWithDynamicObject(player);
            String failString = "Collision with Player position of " + pos;
            assertTrue(failString, new Vector2D(pos.getX(), shifted.getY()).equals(player.getLocation())
                    || new Vector2D(shifted.getX(), pos.getY()).equals(player.getLocation()));
        }
    }

    @Test
    public void testWallCollisionsCompleteOverlap() {
        Player player = new Player(1, 1, 10);
        player.getHitbox().setOffset(0.1, 0.1);
        player.getHitbox().setDimensions(0.8, 0.8);
        Wall w = new Wall(1, 1);
        w.getHitbox().setOffset(0, 0);
        w.getHitbox().setDimensions(1, 1);

        w.collideWithDynamicObject(player);
        assertTrue(new Vector2D(1.0, 0.1).equals(player.getLocation())
                || new Vector2D(1.9, 1.0).equals(player.getLocation())
                || new Vector2D(1.0, 1.9).equals(player.getLocation())
                || new Vector2D(0.1, 1.0).equals(player.getLocation()));

        Demon demon = new Demon(1, 1);
        demon.getHitbox().setOffset(0, 0);
        demon.getHitbox().setDimensions(1, 1);
        w.collideWithDynamicObject(demon);
        assertTrue(new Vector2D(1.0, 0.0).equals(demon.getLocation())
                || new Vector2D(2.0, 1.0).equals(demon.getLocation())
                || new Vector2D(1.0, 2.0).equals(demon.getLocation())
                || new Vector2D(0.0, 1.0).equals(demon.getLocation()));
    }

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

    @Test
    public void testupdateObject() {
        PhysicsEngine engine = new PhysicsEngine();

        //
        Player p1_initial = new Player(10.0, 20.0, 1);
        p1_initial.getVelocity().setX(5.0);
        p1_initial.getVelocity().setY(-2.0);

        Player p1_expected = new Player(20.0, 16.0, 1);
        p1_expected.getVelocity().setX(5.0);
        p1_expected.getVelocity().setY(-2.0);

        engine.updateObject(2.0, p1_initial);
        comparePlayers(p1_expected, p1_initial);


        Player p2_initial = new Player(50.0, 50.0, 1);
        p2_initial.getVelocity().setX(0.0);
        p2_initial.getVelocity().setY(0.0);

        Player p2_expected = new Player(50.0, 50.0, 1);
        p2_expected.getVelocity().setX(0.0);
        p2_expected.getVelocity().setY(0.0);

        engine.updateObject(5.0, p2_initial);
        comparePlayers(p2_expected, p2_initial);


        Player p3_initial = new Player(5.0, 5.0, 1);
        p3_initial.getVelocity().setX(100.0);
        p3_initial.getVelocity().setY(-100.0);

        Player p3_expected = new Player(5.0, 5.0, 1);
        p3_expected.getVelocity().setX(100.0);
        p3_expected.getVelocity().setY(-100.0);
        Player p4_initial = new Player(0.0, 0.0, 1);
        p4_initial.getVelocity().setX(-10.0);
        p4_initial.getVelocity().setY(-5.0);
        Player p4_expected = new Player(-20.0, -10.0, 1);
        p4_expected.getVelocity().setX(-10.0);
        p4_expected.getVelocity().setY(-5.0);
        engine.updateObject(2.0, p4_initial);
        TestUtils.comparePlayers(p4_expected, p4_initial);

        // 5. Negative initial location
        Player p5_initial = new Player(-100.0, -100.0, 1);
        p5_initial.getVelocity().setX(10.0);
        p5_initial.getVelocity().setY(10.0);
        Player p5_expected = new Player(-90.0, -90.0, 1);
        p5_expected.getVelocity().setX(10.0);
        p5_expected.getVelocity().setY(10.0);
        engine.updateObject(1.0, p5_initial);
        TestUtils.comparePlayers(p5_expected, p5_initial);

        // 6. Non-whole delta time
        Player p6_initial = new Player(0.0, 0.0, 1);
        p6_initial.getVelocity().setX(10.0);
        p6_initial.getVelocity().setY(20.0);
        Player p6_expected = new Player(5.0, 10.0, 1);
        p6_expected.getVelocity().setX(10.0);
        p6_expected.getVelocity().setY(20.0);
        engine.updateObject(0.5, p6_initial);
        TestUtils.comparePlayers(p6_expected, p6_initial);

        // 7. Zero delta time
        Player p7_initial = new Player(10.0, 10.0, 1);
        p7_initial.getVelocity().setX(1000.0);
        p7_initial.getVelocity().setY(1000.0);
        Player p7_expected = new Player(10.0, 10.0, 1);
        p7_expected.getVelocity().setX(1000.0);
        p7_expected.getVelocity().setY(1000.0);
        engine.updateObject(0.0, p7_initial);
        TestUtils.comparePlayers(p7_expected, p7_initial);

        // 8. Velocity with one component zero
        Player p8_initial = new Player(5.0, 5.0, 1);
        p8_initial.getVelocity().setX(0.0);
        p8_initial.getVelocity().setY(10.0);
        Player p8_expected = new Player(5.0, 25.0, 1);
        p8_expected.getVelocity().setX(0.0);
        p8_expected.getVelocity().setY(10.0);
        engine.updateObject(2.0, p8_initial);
        TestUtils.comparePlayers(p8_expected, p8_initial);

        // 9. Large numbers for values
        Player p9_initial = new Player(10000.0, 20000.0, 1);
        p9_initial.getVelocity().setX(500.0);
        p9_initial.getVelocity().setY(-200.0);
        Player p9_expected = new Player(15000.0, 18000.0, 1);
        p9_expected.getVelocity().setX(500.0);
        p9_expected.getVelocity().setY(-200.0);
        engine.updateObject(10.0, p9_initial);
        TestUtils.comparePlayers(p9_expected, p9_initial);

        // 10. Small non-whole numbers
        Player p10_initial = new Player(0.1, 0.1, 1);
        p10_initial.getVelocity().setX(0.2);
        p10_initial.getVelocity().setY(0.2);
        Player p10_expected = new Player(0.2, 0.2, 1);
        p10_expected.getVelocity().setX(0.2);
        p10_expected.getVelocity().setY(0.2);
        engine.updateObject(0.5, p10_initial);
        TestUtils.comparePlayers(p10_expected, p10_initial);

        // 11. Crossing from negative to positive
        Player p11_initial = new Player(-5.0, -10.0, 1);
        p11_initial.getVelocity().setX(5.0);
        p11_initial.getVelocity().setY(10.0);
        Player p11_expected = new Player(5.0, 10.0, 1);
        p11_expected.getVelocity().setX(5.0);
        p11_expected.getVelocity().setY(10.0);
        engine.updateObject(2.0, p11_initial);
        TestUtils.comparePlayers(p11_expected, p11_initial);

        // 12. Both velocity and dt are non-whole
        Player p12_initial = new Player(1.0, 1.0, 1);
        p12_initial.getVelocity().setX(1.5);
        p12_initial.getVelocity().setY(-1.5);
        Player p12_expected = new Player(1.75, 0.25, 1);
        p12_expected.getVelocity().setX(1.5);
        p12_expected.getVelocity().setY(-1.5);
        engine.updateObject(0.5, p12_initial);
        TestUtils.comparePlayers(p12_expected, p12_initial);
        Player p14_initial = new Player(10.0, 10.0, 1);
        p14_initial.getVelocity().setX(2.0);
        p14_initial.getVelocity().setY(-3.0);
        Player p14_expected = new Player(8.0, 13.0, 1);
        p14_expected.getVelocity().setX(2.0);
        p14_expected.getVelocity().setY(-3.0);
        engine.updateObject(-1.0, p14_initial);
        TestUtils.comparePlayers(p14_expected, p14_initial);

        Player p15_initial = new Player(0.0, 0.0, 1);
        p15_initial.getVelocity().setX(1e-9);
        p15_initial.getVelocity().setY(1e-9);
        Player p15_expected = new Player(1e-9, 1e-9, 1);
        p15_expected.getVelocity().setX(1e-9);
        p15_expected.getVelocity().setY(1e-9);
        engine.updateObject(1.0, p15_initial);
        TestUtils.comparePlayers(p15_expected, p15_initial);

        Player p16_initial = new Player(0.0, 0.0, 1);
        p16_initial.getVelocity().setX(100.0);
        p16_initial.getVelocity().setY(100.0);
        Player p16_expected = new Player(1e-7, 1e-7, 1);
        p16_expected.getVelocity().setX(100.0);
        p16_expected.getVelocity().setY(100.0);
        engine.updateObject(1e-9, p16_initial);
        TestUtils.comparePlayers(p16_expected, p16_initial);
        engine.updateObject(0.0, p3_initial);
        comparePlayers(p3_expected, p3_initial);




        }
        //</editor-fold>
    /*
    updateObject
To test this method: create a Player object,
set the x, y of its location and velocity to known values,
call updateObject with the player and a dt of your choice,
do the math to compute the expected x and y for the player location after the update and assert that the actual x and y match this expectation.
You can pass in Player objects into this method even though it takes in DynamicGameObjects. You will have to do this as you cannot directly instantiate a DynamicGameObject as it is an abstract class. More on this topic will be discussed in the future.
You may find it easier to create two Player objects, one whose location and velocity you manually update, and one that is updated by the updateObject method. This way, you can make use of the comparePlayers method.
detectCollision
To test this method, you can create multiple hitbox objects with different locations and dimensions.
You should manually calculate if these two hitboxes are overlapping and assert that the method returns true or false as appropriate.
Note that Hitbox has two constructors. It is sufficient to test this method
only using Hitboxes that use the constructor with two parameters: location and dimension.
The other constructor takes in a third parameter for offset which you do not need to use.
getOverlap
You DO NOT need to test the getOverlap method. Tests are provided for you in the TestTask1 class, which you may use to help you write the method itself.
Wall
You DO NOT need to test the collideWithDynamicObject method. Tests are provided for you in the TestTask1 class, which you may use to help you write the method itself.
     */

        @Test
        public void testdetectCollision(){
            PhysicsEngine engine = new PhysicsEngine();
            Hitbox hb1 = new Hitbox(new Vector2D(10.0, 10.0), new Vector2D(5.0, 5.0));
            Hitbox hb2 = new Hitbox(new Vector2D(11.0, 11.0), new Vector2D(5.0, 5.0));
            assertTrue(engine.detectCollision(hb1, hb2));
            Hitbox hb3 = new Hitbox(new Vector2D(11.0, 11.0), new Vector2D(1.0, 1.0));
            assertTrue(engine.detectCollision(hb1, hb3));

            Hitbox hb4 = new Hitbox(new Vector2D(20.0, 20.0), new Vector2D(1.0, 1.0));
            assertFalse(engine.detectCollision(hb1, hb4));
            Hitbox hb5 = new Hitbox(new Vector2D(15.0, 10.0), new Vector2D(2.0, 2.0));
            assertFalse(engine.detectCollision(hb1, hb5));
            Hitbox hb6 = new Hitbox(new Vector2D(15.0, 15.0), new Vector2D(1.0, 1.0));
            assertFalse(engine.detectCollision(hb1, hb6));

            Hitbox hb7 = new Hitbox(new Vector2D(5.0, 0.0), new Vector2D(1.0, 10.0));
            Hitbox hb8 = new Hitbox(new Vector2D(5.5, 0.0), new Vector2D(1.0, 10.0));
            assertTrue(engine.detectCollision(hb7, hb8));

            Hitbox hb9 = new Hitbox(new Vector2D(0.0, 5.0), new Vector2D(10.0, 1.0));
            Hitbox hb10 = new Hitbox(new Vector2D(0.0, 5.5), new Vector2D(10.0, 1.0));
            assertTrue(engine.detectCollision(hb9, hb10));

            Hitbox hb11 = new Hitbox(new Vector2D(0.0, 0.0), new Vector2D(5.0, 5.0));
            Hitbox hb12 = new Hitbox(new Vector2D(4.0, 4.0), new Vector2D(5.0, 5.0));
            assertTrue(engine.detectCollision(hb11, hb12));

            Hitbox hb13 = new Hitbox(new Vector2D(0.5, 0.5), new Vector2D(2.5, 2.5));
            Hitbox hb14 = new Hitbox(new Vector2D(1.5, 1.5), new Vector2D(2.5, 2.5));
            assertTrue(engine.detectCollision(hb13, hb14));

            Hitbox hb15 = new Hitbox(new Vector2D(-10.0, -10.0), new Vector2D(5.0, 5.0));
            Hitbox hb16 = new Hitbox(new Vector2D(-9.0, -9.0), new Vector2D(5.0, 5.0));
            assertTrue(engine.detectCollision(hb15, hb16));

            Hitbox hb17 = new Hitbox(new Vector2D(-50.0, -50.0), new Vector2D(5.0, 5.0));
            assertFalse(engine.detectCollision(hb15, hb17));

            Hitbox hb18 = new Hitbox(new Vector2D(3.0, 3.0), new Vector2D(2.5, 2.5));
            assertFalse(engine.detectCollision(hb13, hb18));

            Hitbox hb19 = new Hitbox(new Vector2D(0.0, 6.0), new Vector2D(10.0, 1.0));
            assertFalse(engine.detectCollision(hb9, hb19));

            Hitbox hb20 = new Hitbox(new Vector2D(0.0, 0.0), new Vector2D(10.0, 10.0));
            Hitbox hb21 = new Hitbox(new Vector2D(2.0, 2.0), new Vector2D(8.0, 8.0));
            assertFalse(engine.detectCollision(hb20, hb21));

            Hitbox hb22 = new Hitbox(new Vector2D(0.0, 0.0), new Vector2D(3.0, 3.0));
            Hitbox hb23 = new Hitbox(new Vector2D(3.0, 0.0), new Vector2D(3.0, 3.0));
            assertFalse(engine.detectCollision(hb22, hb23));

            Hitbox hb24 = new Hitbox(new Vector2D(5.0, 0.0), new Vector2D(1.0, 10.0));
            Hitbox hb25 = new Hitbox(new Vector2D(0.0, 5.0), new Vector2D(10.0, 1.0));
            assertTrue(engine.detectCollision(hb24, hb25));

            Hitbox hb26 = new Hitbox(new Vector2D(0.0, 0.0), new Vector2D(10.0, 10.0));
            Hitbox hb27 = new Hitbox(new Vector2D(5.0, 5.0), new Vector2D(0.0, 0.0));
            assertTrue(engine.detectCollision(hb26, hb27));

            Hitbox hb28 = new Hitbox(new Vector2D(0.0, 10.0), new Vector2D(10.0, 0.0));
            assertFalse(engine.detectCollision(hb26, hb28));

            Hitbox hb29 = new Hitbox(new Vector2D(5.0, 2.0), new Vector2D(0.0, 6.0));
            assertTrue(engine.detectCollision(hb26, hb29));

            Hitbox hb30 = new Hitbox(new Vector2D(5.0, 5.0), new Vector2D(-5.0, -5.0));
            Hitbox hb31 = new Hitbox(new Vector2D(6.0, 6.0), new Vector2D(1.0, 1.0));
            assertFalse(engine.detectCollision(hb30, hb31));

            Hitbox hb32 = new Hitbox(new Vector2D(4.0, 4.0), new Vector2D(1.0, 1.0));
            assertTrue(engine.detectCollision(hb30, hb32));
        }

        }

