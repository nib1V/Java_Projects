package SorryBoardGame.Model.Square;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import java.util.Stack;

public class StartSquare extends Square{
    private final Stack<Pawn> pawnStack = new Stack<>();

    /**
     * Constructor of {@code StartSquare} Class.<br>
     * <b>Pre-Condition:</b> The given Color is one of the available ones from
     * the {@code Resources} Class.<br>
     * <b>Post-Condition:</b> The Square created is a starting square.
     * @class StartSquare
     * @param Color the color of the HomeSquare
     */
    public StartSquare(int Color){
        super(0);
        setColor(Color);
    }

    /**
     * Transformer method of {@code StartSquare} Class.<br>
     * <b>Pre-Condition:</b> The Player has been initialized and so have the pawns.<br>
     * <b>Post-Condition:</b> Adds the pawns of the player to the startSquare at the start of the game.
     * @class StartSquare
     */
    public void initializePawns(Player player){
        pawnStack.push(player.getPawn(0));
        pawnStack.push(player.getPawn(1));
        setHasPawn(true);
    }

    /**
     * Transformer method of {@code StartSquare} Class.<br>
     * <b>Pre-Condition:</b> The StartSquare must not be empty.<br>
     * <b>Post-Condition:</b> Removes the pawn in the StartSquare.
     * @class StartSquare
     */
    public void removePawn(Pawn pawn){     //FIX THIS!!
        if (!pawnStack.isEmpty()){
            if (pawnStack.size() == 2){
                if (pawnStack.get(0) == pawn){
                    Pawn p = pawnStack.pop();
                    pawnStack.pop();
                    pawnStack.push(p);
                }
                else{
                    pawnStack.pop();
                }
            }
            else{
                pawnStack.pop();
            }
        }
        setHasPawn(false);
    }

    /**
     * Transformer method of {@code StartSquare} Class.<br>
     * <b>Post-Condition:</b> Sets the hasPawn field of Square based on the isEmpty() method
     * of the pawnStack of the StartSquare.
     * @class StartSquare
     * @param val Here becomes unused since capacity does the same thing
     */
    @Override
    public void setHasPawn(boolean val){
        super.setHasPawn(!pawnStack.isEmpty());
    }

    /**
     * Accessor method of {@code StartSquare} Class.<br>
     * <b>Pre-Condition:</b> The StartSquare must not be empty.<br>
     * <b>Post-Condition:</b> Returns the pawn that was last entered and on top of the pawnStack
     * @class StartSquare
     */
    @Override
    public Pawn getPawn() {     //FIX THIS!!
        return pawnStack.peek();
    }

    /**
     * Accessor method of {@code StartSquare} Class.<br>
     * <b>Post-Condition:</b> Returns the pawnStack.
     * @class StartSquare
     */
    public Stack<Pawn> getPawns() {return pawnStack;}

    /**
     * Transformer method of {@code StartSquare} Class.<br>
     * <b>Post-Condition:</b> Inserts a Pawn into the StartSquare.
     * @class StartSquare
     * @param pawn the pawn to be placed in the StartSquare
     */
    @Override
    public void setPawn(Pawn pawn, Board board) {   //FIX THIS!!
        if (pawnStack.size() != 2)
            pawnStack.push(pawn);
        setHasPawn(true);
        pawn.setCurrSquare(this);
        pawn.setStatus(false);
        pawn.setExactPosition(0);
    }

    /**
     * Observer method of {@code StartSquare} Class.<br>
     * <b>Post-Condition:</b> Returns a boolean value on whether there is a second pawn in the start square.
     * @class StartSquare
     */
    public boolean hasPawn2(){
        return pawnStack.size() == 2;
    }

    /**
     * Observer method of {@code StartSquare} Class.<br>
     * <b>Post-Condition:</b> Returns a boolean value on whether there is a pawn in the start square.
     * @class StartSquare
     */
    public boolean hasPawn1(){
        return !pawnStack.isEmpty();
    }

    /**
     * Observer method of {@code StartSquare} Class.<br>
     * <b>Post-Condition:</b> Returns a boolean value on whether there is any pawn in the start square.
     * @class StartSquare
     */
    public boolean hasPawns(){
        return hasPawn1() || hasPawn2();
    }

    /**
     * Observer method of {@code StartSquare} Class.<br>
     * <b>Post-Condition:</b> Returns the same value as the hasPawns() method.
     * @class StartSquare
     */
    @Override
    public boolean hasPawn(){
        return hasPawns();
    }
}
