package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.EndSlideSquare;
import SorryBoardGame.Model.Square.StartSquare;

import static SorryBoardGame.Model.Resources.RED;

public class NumberTwoCard extends NumberCard{
    private String card = "SorryBoardGame/Assets/cards/card2.png";

    /**
     * Constructor of {@code NumberTwoCard} Class.<br>
     * <b>Post-Condition:</b> Initializes a NumberCard with the value(=2).
     * @class NumberTwoCard
     */
    public NumberTwoCard(){super(2);}

    /**
     * Accessor method of {@code NumberTwoCard} Class.<br>
     * <b>Post-Condition:</b> Returns a path to the image of the front of the card.
     * @class NumberTwoCard
     */
    @Override
    public String getCard() {return card;}

    /**
     * Transformer method of {@code NumberTwoCard} Class.<br>
     * <b>Pre-Condition:</b> The pawn given must be a currently active pawn.<br>
     * <b>Post-Condition:</b> Moves the pawn 2 squares forward, or it moves a Pawn out
     * of the Start Square and at the end of the round the Player plays again.
     * @class NumberTwoCard
     * @param p the pawn about to be moved
     * @param b the board in which the pawn is moved in
     */
    @Override
    public boolean movePawn(Pawn p, Board b) {
        boolean flag = false;

        Player player;
        if (b.getPlayers()[0].getPawn(0) == p || b.getPlayers()[0].getPawn(1) == p) player = b.getPlayers()[0];
        else player = b.getPlayers()[1];

        if (p.getStatus()){
            //Calculate a move according to the card
        }
        else {
            if (b.getStart(player).hasPawn()){
                Pawn tempPawn = b.getStart(player).getPawn();
                EndSlideSquare start;
                if (player.getColor() == RED)
                    start = (EndSlideSquare) b.getSquares()[0][4];
                else
                    start = (EndSlideSquare) b.getSquares()[15][11];

                StartSquare tempSquare = (StartSquare) tempPawn.getCurrSquare();
                tempSquare.setHasPawn(false);
                tempSquare.removePawn(tempPawn);
                tempPawn.setCurrSquare(start);
                start.setPawn(p, b);
                flag = true;
//                if (!start.hasPawn()){
//                    flag = true;
//                }
            }
        }
        return flag;
    }
}
