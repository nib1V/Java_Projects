package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;

public class NumberTenCard extends NumberCard{
    private String card = "SorryBoardGame/Assets/cards/card10.png";

    /**
     * Constructor of {@code NumberTenCard} Class.<br>
     * <b>Post-Condition:</b> Initializes a NumberCard with the value(=10).
     * @class NumberTenCard
     */
    public NumberTenCard(){super(10);}

    /**
     * Accessor method of {@code NumberTenCard} Class.<br>
     * <b>Post-Condition:</b> Returns a path to the image of the front of the card.
     * @class NumberTenCard
     */
    @Override
    public String getCard() {return card;}

    /**
     * Transformer method of {@code NumberTenCard} Class.<br>
     * <b>Pre-Condition:</b> The pawn given must be a currently active pawn.<br>
     * <b>Post-Condition:</b> Moves the pawn 10 squares forward or 1 square back.
     * @class NumberTenCard
     * @param p the pawn about to be moved
     * @param b the board in which the pawn is moved in
     */
    @Override
    public boolean movePawn(Pawn p, Board b) {return false;}    //Temporary until I add implementation
}
