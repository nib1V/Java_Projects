package SorryBoardGame.Model.Square;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;

public class SimpleSquare extends Square{
    private Pawn pawn;
    private final int position;
    /**
     * Constructor of {@code SimpleSqurare} Class.<br>
     * <b>Post-Condition:</b> Creates a Default white Square.
     * @class SimpleSquare
     */
    public SimpleSquare(Pawn pawn, int position){
        super();
        this.pawn = pawn;
        this.position = position;
    }

    public int getPosition() {return position;}

    /**
     * Transformer of {@code SimpleSquare} Class.<br>
     * <b>Pre-Condition:</b> The Given Pawn must align to the game's state.<br>
     * <b>Post-Condition:</b> The Pawn is placed in the square or if there is another
     * one in the same square then the Pawn replaces it.
     * @class SimpleSquare
     * @param pawn the pawn to be placed in the square
     */
    @Override
    public void setPawn(Pawn pawn, Board board) {
        this.pawn = pawn;    //More here
    }
}
