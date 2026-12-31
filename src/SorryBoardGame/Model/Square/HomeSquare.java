package SorryBoardGame.Model.Square;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;

import java.util.Stack;

public class HomeSquare extends Square{
    private final Stack<Pawn> pawnStack = new Stack<>();
    /**
     *  Constructor of {@code HomeSquare} Class.<br>
     *  <b>Pre-Condition:</b> The given color must be either red or yellow.<br>
     *  <b>Post-Condition:</b> Initializes the HomeSquare.
     * @class HomeSquare
     * @param Color the color of the HomeSquare
     */
    public HomeSquare(int Color, int position){
        super(position);
        setColor(Color);
    }

    /**
     * Transformer method of {@code HomeSquare} Class.<br>
     * <b>Post-Condition:</b> Sets the hasPawn field of Square based on the capacity of the
     * HomeSquare.
     * @class HomeSquare
     * @param val Here becomes unused since capacity does the same thing
     */
    @Override
    public void setHasPawn(boolean val){
        super.setHasPawn(!pawnStack.isEmpty());
    }

    /**
     * Accessor method of {@code HomeSquare} Class.<br>
     * <b>Pre-Condition:</b> The HomeSquare must not be empty<br>
     * <b>Post-Condition:</b> Returns the pawn in top of the Stack
     * @class HomeSquare
     */
    @Override
    public Pawn getPawn(){return pawnStack.peek();}

    /**
     * Accessor method of {@code HomeSquare} Class.<br>
     * <b>Post-Condition:</b> Returns the pawnStack.
     * @class HomeSquare
     */
    public Stack<Pawn> getPawns() {return pawnStack;}

    /**
     * Transformer method of {@code HomeSquare} Class.<br>
     * <b>Pre-Condition:</b> The capacity isn't zero.<br>
     * <b>Post-Condition:</b> Inserts a Pawn into the HomeSquare.
     * @class HomeSquare
     * @param pawn the pawn to be placed in the HomeSquare
     */
    @Override
    public void setPawn(Pawn pawn, Board board) {
        if (pawnStack.size() != 2)
            pawnStack.push(pawn);
        setHasPawn(true);
        pawn.setStatus(false);
        pawn.setCurrSquare(this);
        pawn.setExactPosition(66);
    }

    /**
     * Observer method of {@code HomeSquare} Class.<br>
     * <b>Post-Condition:</b> Returns a boolean value on whether there is a second pawn in the home square.
     * @class HomeSquare
     */
    public boolean hasPawn2(){
        return pawnStack.size() == 2;
    }

    /**
     * Observer method of {@code HomeSquare} Class.<br>
     * <b>Post-Condition:</b> Returns a boolean value on whether there is a pawn in the home square.
     * @class HomeSquare
     */
    public boolean hasPawn1(){
        return !pawnStack.isEmpty();
    }

    /**
     * Observer method of {@code HomeSquare} Class.<br>
     * <b>Post-Condition:</b> Returns a boolean value on whether there is any pawn in the home square.
     * @class HomeSquare
     */
    public boolean hasPawns(){
        return hasPawn1() || hasPawn2();
    }

    /**
     * Observer method of {@code HomeSquare} Class.<br>
     * <b>Post-Condition:</b> Returns the same value as the hasPawns() method.
     * @class HomeSquare
     */
    @Override
    public boolean hasPawn(){
        return hasPawns();
    }
}
