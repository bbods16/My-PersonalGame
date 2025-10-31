package app.gameengine;


import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.Arrays;

import app.display.common.Background;
import app.gameengine.model.gameobjects.DynamicGameObject;
import app.gameengine.model.gameobjects.StaticGameObject;
import app.games.commonobjects.Goal;
import app.games.commonobjects.InfoNode;
import app.games.commonobjects.Wall;
import app.games.mario.*;
import app.games.topdownobjects.Demon;
import app.games.topdownobjects.TopDownLevel;
import app.games.topdownobjects.Tower;
import org.junit.Test;

/**
 * Static class for creating levels from formatted csv files.
 */
public class LevelParser {
    private static ArrayList<String> readFile(String filename){
        try{
            return new ArrayList<String>(Files.readAllLines(Paths.get("data/levels/"+filename)));
        }catch (IOException e){
            return null;
        }
    }
    /**
     * Parse the csv file at the given location within the levels directory, and
     * return the level which that file represents.
     * 
     * @param game the game the level will be part of
     * @param path the path within the levels directory to the level
     * @return the parsed level
     */

    public static Level parseLevel(Game game, String path) {

            ArrayList<String> lines = readFile(path);
            if(lines== null){
                return null;
            }
                String[] lev = lines.get(0).split(",");
                if(lev[0].equals("TopDownLevel")) {
                    Level level = new TopDownLevel(game, Integer.parseInt(lev[2]), Integer.parseInt(lev[3]), lev[1]);
                    String[] playerstart = lines.get(1).split(",");
                    level.setPlayerStartLocation(Double.parseDouble(playerstart[1]), Double.parseDouble(playerstart[2]));
                    ArrayList<String> back = new ArrayList<>(Arrays.asList(lines.get(2).split(",")));
                    level.setBackground(readBackground(back));
                    for (int x = 0; x < lines.size(); x++) {
                        ArrayList<String> lst = new ArrayList<>(Arrays.asList(lines.get(x).split(",")));
                        if (lst.get(0).equals("DynamicGameObject")) {
                            DynamicGameObject nex = readDynamicObject(game, level, lst);
                            if (nex != null) {
                                level.getDynamicObjects().add(nex);
                            }
                        } else if (lst.get(0).equals("StaticGameObject")) {
                            StaticGameObject nex = readStaticObject(game, level, lst);
                            if (nex != null) {
                                level.getStaticObjects().add(nex);
                            }

                        }

                    }
                    return level;
                }
                if(lev[0].equals("MarioLevel")) {
                    Level level = new MarioLevel(game, Integer.parseInt(lev[2]), Integer.parseInt(lev[3]), lev[1]);
                    String[] playerstart = lines.get(1).split(",");
                    level.setPlayerStartLocation(Double.parseDouble(playerstart[1]), Double.parseDouble(playerstart[2]));
                    ArrayList<String> back = new ArrayList<>(Arrays.asList(lines.get(2).split(",")));
                    level.setBackground(readBackground(back));
                    for (int x = 0; x < lines.size(); x++) {
                        ArrayList<String> lst = new ArrayList<>(Arrays.asList(lines.get(x).split(",")));
                        if (lst.get(0).equals("DynamicGameObject")) {
                            DynamicGameObject nex = readDynamicObject(game, level, lst);
                            if (nex != null) {
                                level.getDynamicObjects().add(nex);
                            }
                        } else if (lst.get(0).equals("StaticGameObject")) {
                            StaticGameObject nex = readStaticObject(game, level, lst);
                            if (nex != null) {
                                level.getStaticObjects().add(nex);
                            }

                        }

                    }
                    return level;
                }
                return null;




//

    }

    /**
     * Creates and returns a {@code Background} object as defined by the input list
     * of properties. If the first item in {@code split} must be either
     * <i>BackgroundImage</i> or <i>BackgroundTile</i>.
     * <p>
     * If the line defines a <i>BackgroundImage</i>, the following entries must all
     * be strings specifying the filepaths of those backgrounds within the
     * background directory. If multiple images are specified, they will be layered
     * back to front with evenly spaced parallax ratios from 0.0 to 1.0.
     * <p>
     * If the line defines a <i>BackgroundTile</i>, the following entries must be a
     * string specifying the filepath of that tile sprite sheet within the sprites
     * directory and two ints for the column and row within that sprite sheet, in
     * that order.
     * 
     * @param split the split line from the csv file describing the object
     * @return the background that is described by {@code split}
     */
    public static Background readBackground(ArrayList<String> split) {
        switch (split.get(0)) {
            case "BackgroundImage":
                return new Background(new ArrayList<>(split.subList(1, split.size())));
            case "BackgroundTile":
            default:
                int column = Integer.parseInt(split.get(2));
                int row = Integer.parseInt(split.get(3));
                return new Background(split.get(1), column, row);
        }
    }

    /**
     * Creates and returns a {@code DynamicGameObject} as defined by the input list
     * of properties. The format of the input {@code ArrayList} is:
     * <p>
     * "DynamicGameObject,SubType,x,y,..."
     * <p>
     * Where SubType is the name of the class, x and y are the location of the
     * object, and any following items are additional constructor parameters.
     * 
     * @param game  the game this object will be a member of
     * @param level the level this object will be a member of
     * @param split the split line from the csv file describing the object
     * @return the object that is described by {@code split}
     */
    public static DynamicGameObject readDynamicObject(Game game, Level level, ArrayList<String> split) {
        double x = Double.parseDouble(split.get(2));
        double y = Double.parseDouble(split.get(3));
        switch (split.get(1)) {
            case "Demon":
                return new Demon(x, y, Integer.parseInt(split.get(4)), Integer.parseInt(split.get(5)));
            case "Tower":
                return new Tower(x, y);
            case "Goomba":
                return new Goomba(x,y);
            case "Koopa":
                return new Koopa(x,y);
            default:
                String line = String.join(",", split);
                System.out.println("** Dynamic object for line \"" + line + "\" could not be read **");
                return null;
        }
    }

    /**
     * Creates and returns a {@code StaticGameObject} as defined by the input list
     * of properties. The format of the input {@code ArrayList} is:
     * <p>
     * "StaticGameObject,SubType,x,y,..."
     * <p>
     * Where SubType is the name of the class, x and y are the location of the
     * object, and any following items are additional constructor parameters.
     * 
     * @param game  the game this object will be a member of
     * @param level the level this object will be a member of
     * @param split the split line from the csv file describing the object
     * @return the object that is described by {@code split}
     */
    public static StaticGameObject readStaticObject(Game game, Level level, ArrayList<String> split) {
        double x = Double.parseDouble(split.get(2));
        double y = Double.parseDouble(split.get(3));
        switch (split.get(1)) {
            case "Wall":
                return new Wall(x, y);
            case "Goal":
                return new Goal(x, y, game);
            case "InfoNode":
                return new InfoNode(x, y, split.get(4));
            case "Block":
                return new Block(x,y);
            case "Bricks":
                return new Block(x,y,"Bricks");
            case "Ground":
                return new Block(x,y,"Ground");
            case "PipeStem":
                return new PipeStem(x,y);
            case "PipeEnd":
                return new PipeEnd(x,y);
            case "HiddenBlock":
                return new HiddenBlock(x,y);
            case "QuestionBlock":
                return new QuestionBlock(x,y);
            case "Flag":
                return new Flag(x,y,game);
            default:
                String line = String.join(",", split);
                System.out.println("** Static object for line \"" + line + "\" could not be read **");
                return null;

        }
    }


}

