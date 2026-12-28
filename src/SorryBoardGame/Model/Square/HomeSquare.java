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
     * <b>Post-Condition:</b> Returns the pawn in the HomeSquare or the first one
     * if there are two pawns in there.
     * @class HomeSquare
     */
    @Override
    public Pawn getPawn(){
        Pawn p = pawnStack.pop();
        pawnStack.push(p);
        return p;
    }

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
    }

    public boolean hasPawn2(){
        return pawnStack.size() == 2;
    }

    public boolean hasPawn1(){
        return !pawnStack.isEmpty();
    }

    public boolean hasPawns(){
        return hasPawn1() || hasPawn2();
    }

    @Override
    public boolean hasPawn(){
        return hasPawns();
    }
}
