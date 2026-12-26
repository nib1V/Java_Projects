package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;

public class NumberSevenCard extends NumberCard{
    private final String card = "SorryBoardGame/Assets/cards/card7.png";

    /**
     * Constructor of {@code NumberSevenCard} Class.<br>
     * <b>Post-Condition:</b> Initializes a NumberCard with the value(=7).
     * @class NumberSevenCard
     */
    public NumberSevenCard(){super(7);}

    /**
     * Accessor method of {@code NumberSevenCard} Class.<br>
     * <b>Post-Condition:</b> Returns a path to the image of the front of the card.
     * @class NumberSevenCard
     */
    @Override
    public String getCard() {return card;}

    /**
     * Transformer method of {@code NumberSevenCard} Class.<br>
     * <b>Pre-Condition:</b> The pawn given must be a currently active pawn.<br>
     * <b>Post-Condition:</b> Moves the pawn 7 squares forward or is split between two pawns
     * (for example: 4 and 3, 2 and 5, 1 and 6).
     * @class NumberSevenCard
     * @param p the pawn about to be moved
     * @param b the board in which the pawn is moved in
     */
    @Override
    public boolean movePawn(Pawn p, Board b) {return false;}    //Temporary until I add implementation
}
