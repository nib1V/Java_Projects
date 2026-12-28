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

    public void initializePawns(Player player){
        pawnStack.push(player.getPawn(0));
        pawnStack.push(player.getPawn(1));
        setHasPawn(true);
    }

    /**
     * Transformer method of {@code StartSquare} Class.<br>
     * <b>Pre-Condition:</b> The StartSquare must not be empty.<br>
     * <b>Post-Condition:</b> Removes the pawn in the StartSquare or the first one
     * if there are two pawns in there.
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
     * <b>Post-Condition:</b> Sets the hasPawn field of Square based on the capacity of the
     * StartSquare.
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
     * <b>Post-Condition:</b> Returns the pawn in the StartSquare or the first one
     * if there are two pawns in there.
     * @class StartSquare
     */
    @Override
    public Pawn getPawn() {     //FIX THIS!!
        return pawnStack.peek();
    }

    public Stack<Pawn> getPawns() {return pawnStack;}

    /**
     * Transformer method of {@code StartSquare} Class.<br>
     * <b>Pre-Condition:</b> The capacity isn't zero.<br>
     * <b>Post-Condition:</b> Inserts a Pawn into the StartSquare.
     * @class StartSquare
     * @param pawn the pawn to be placed in the StartSquare
     */
    @Override
    public void setPawn(Pawn pawn, Board board) {   //FIX THIS!!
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
