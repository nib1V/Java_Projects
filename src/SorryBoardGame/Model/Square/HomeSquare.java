package SorryBoardGame.Model.Square;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;

public class HomeSquare extends Square{
    private Pawn[] pawns = new Pawn[2];
    private int capacity = 2;
    private final int position;
    /**
     *  Constructor of {@code HomeSquare} Class.<br>
     *  <b>Pre-Condition:</b> The given color must be either red or yellow.<br>
     *  <b>Post-Condition:</b> Initializes the HomeSquare.
     * @class HomeSquare
     * @param Color the color of the HomeSquare
     */
    public HomeSquare(int Color, int position){
        super();
        setColor(Color);
        this.position = position;
    }

    public int getPosition() {return position;}

    /**
     * Transformer method of {@code HomeSquare} Class.<br>
     * <b>Post-Condition:</b> Sets the hasPawn field of Square based on the capacity of the
     * HomeSquare.
     * @class HomeSquare
     * @param val Here becomes unused since capacity does the same thing
     */
    @Override
    public void setHasPawn(boolean val){
        super.setHasPawn(capacity < 2);
    }

    /**
     * Accessor method of {@code HomeSquare} Class.<br>
     * <b>Pre-Condition:</b> The HomeSquare must not be empty<br>
     * <b>Post-Condition:</b> Returns the pawn in the HomeSquare or the first one
     * if there are two pawns in there.
     * @class HomeSquare
     */
    @Override
    public Pawn getPawn(){return pawns[capacity - 1];}

    public Pawn[] getPawns() {return pawns;}

    /**
     * Transformer method of {@code HomeSquare} Class.<br>
     * <b>Pre-Condition:</b> The capacity isn't zero.<br>
     * <b>Post-Condition:</b> Inserts a Pawn into the HomeSquare.
     * @class HomeSquare
     * @param pawn the pawn to be placed in the HomeSquare
     */
    @Override
    public void setPawn(Pawn pawn, Board board) {this.pawns[--capacity] = pawn;}

    public boolean hasPawn2(){
        return pawns[1] != null;
    }

    public boolean hasPawn1(){
        return pawns[0] != null;
    }

    public boolean hasPawns(){
        return pawns[0] != null || pawns[1] != null;
    }

    @Override
    public boolean hasPawn(){
        return hasPawns();
    }
}
