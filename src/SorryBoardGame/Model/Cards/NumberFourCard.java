package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;

public class NumberFourCard extends NumberCard{
    private String card = "SorryBoardGame/Assets/cards/card4.png";

    /**
     * Constructor of {@code NumberFourCard} Class.<br>
     * <b>Post-Condition:</b> Initializes a NumberCard with the value(=4).
     * @class NumberFourCard
     */
    public NumberFourCard(){super(4);}

    /**
     * Accessor method of {@code NumberFourCard} Class.<br>
     * <b>Post-Condition:</b> Returns a path to the image of the front of the card.
     * @class NumberFourCard
     */
    @Override
    public String getCard() {return card;}

    /**
     * Transformer method of {@code NumberFourCard} Class.<br>
     * <b>Pre-Condition:</b> The pawn given must be a currently active pawn.<br>
     * <b>Post-Condition:</b> Moves the pawn 4 squares backwards.
     * @class NumberFourCard
     * @param p the pawn about to be moved
     * @param b the board in which the pawn is moved in
     */
    @Override
    public boolean movePawn(Pawn p, Board b) {return false;}
}
