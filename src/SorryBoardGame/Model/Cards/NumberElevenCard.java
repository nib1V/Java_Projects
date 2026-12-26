package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;

public class NumberElevenCard extends NumberCard{
    private String card = "SorryBoardGame/Assets/cards/card11.png";

    /**
     * Constructor of {@code NumberEleventCard} Class.<br>
     * <b>Post-Condition:</b> Initializes a NumberCard with the value(=11).
     * @class NumberElevenCard
     */
    public NumberElevenCard(){super(11);}

    /**
     * Accessor method of {@code NumberElevenCard} Class.<br>
     * <b>Post-Condition:</b> Returns a path to the image of the front of the card.
     * @class NumberElevenCard
     */
    @Override
    public String getCard() {return card;}

    /**
     * Transformer method of {@code NumberElevenCard} Class.<br>
     * <b>Pre-Condition:</b> The pawn given must be a currently active pawn.<br>
     * <b>Post-Condition:</b> Moves one Pawn 11 squares forward or switches the position
     * of one of the opponents Pawns with your Pawn of choice.
     * @class NumberElevenCard
     * @param p the pawn about to be moved
     * @param b the board in which the pawn is moved in
     */
    @Override
    public boolean movePawn(Pawn p, Board b) {return false;}
}
