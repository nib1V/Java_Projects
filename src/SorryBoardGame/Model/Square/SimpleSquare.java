package SorryBoardGame.Model.Square;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;

import static SorryBoardGame.Model.Resources.RED;

public class SimpleSquare extends Square{
    private Pawn pawn;
    /**
     * Constructor of {@code SimpleSqurare} Class.<br>
     * <b>Post-Condition:</b> Creates a Default white Square.
     * @class SimpleSquare
     */
    public SimpleSquare(Pawn pawn, int position){
        super(position);
        this.pawn = pawn;
    }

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
        if (hasPawn()){
            Player player;
            if (board.getPlayers()[0].getPawn(0) == pawn ||
                    board.getPlayers()[0].getPawn(1) == pawn) player = board.getPlayers()[0];
            else player = board.getPlayers()[1];

            Pawn p = getPawn();
            Square start;
            if (player.getColor() == RED)
                start = board.getRedStart();
            else
                start = board.getYellowStart();
            p.setCurrSquare(start);
            p.setExactPosition(0);
            p.setStatus(false);
            start.setPawn(p, board);
        }
        super.setPawn(pawn, board);
        setHasPawn(true);
        pawn.setStatus(true);
    }
}
