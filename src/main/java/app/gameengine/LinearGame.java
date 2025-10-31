package app.gameengine;

import app.gameengine.model.datastructures.LinkedListNode;
import app.gameengine.model.gameobjects.Player;

import java.util.LinkedList;

/**
 * A {@code Game} subclass that organizes levels linearly, such that each level
 * has a single "next" level. This is implemented using the
 * {@link LinkedListNode} class.
 * <p>
 * This class implements the functionality to advance to the next level, as well
 * as additional functionality to replace or remove levels by name.
 * 
 * @see LinkedListNode
 * @see Game
 * @see Level
 */
public class LinearGame extends Game {
    private LinkedListNode<Level> head = null;
    int size = 0;

    public LinearGame() {
        super();
    }

    public LinkedListNode<Level> getHead() {
        return head;
    }
    public Level getValue(){
        return this.head.getValue();
    }
    public LinkedListNode<Level> getNext(){
        if (this.head.getNext() == null){
            return null;
        }
        return this.head.getNext();

    }
    public LinkedListNode<Level> getLevelList(){
        if(this.head != null){
            return this.head;
        }
        return null;
    }
    public void setLevelList(LinkedListNode<Level> node){
        this.head = node;





    }
    public void addLevel(Level lvl){
        this.head = new LinkedListNode<>(lvl,this.head);
    }
    //compare function to get the level, if the strings are the same its the right level return it
    public static LinkedListNode<Level> findLevel(String name, LinkedListNode<Level> node){
        // base case levels have the same name return level
        if(name.equals( node.getValue().getName())){
            return node;
        }
        if(node.getNext() != null){
            return findLevel(name, node.getNext());
        }
        return null;
    }
    @Override
    public void advanceLevel() {
        //last level if statement
        if(this.getNext()!= null) {
            LinkedListNode<Level> current = findLevel(this.getCurrentLevel().getName(),this.head);
            if(current != null){
                this.loadLevel(current.getNext().getValue());
            }
            //final

        }
    }
    public static LinkedListNode<Level> previous(String name, LinkedListNode<Level> node){
        if(node.getNext().getValue().getName().equals(name)){
            return node;
        }
        if(node.getNext() != null){
            return previous(name, node.getNext());
        }


        return null;
    }

    public void removeLevelByName(String name){
        LinkedListNode<Level> prev = previous(name, this.head);
        if(prev != null){
            LinkedListNode<Level> found = findLevel(name, this.head);
            if(found.getNext() != null){
                //convert next node store point of the prev node to the next node;
                 prev.setNext(found.getNext());

            }
            else{
                // if removing from the end of the list
                prev.setNext(null);
            }

        }

    }

    public LinearGame(Player player) {
        super(player);
    }

}
