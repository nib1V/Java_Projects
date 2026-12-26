package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;

public class NumberOneCard extends NumberCard{
    private String card = "SorryBoardGame/Assets/cards/card1.png";

    /**
     * Constructor of {@code NumberOneCard} Class.<br>
     * <b>Post-Condition:</b> Initializes a NumberCard with the value(=1).
     * @class NumberOneCard
     */
    public NumberOneCard(){super(1);}

    /**
     * Accessor method of {@code NumberOneCard} Class.<br>
     * <b>Post-Condition:</b> Returns a path to the image of the front of the card.
     * @class NumberOneCard
     */
    @Override
    public String getCard() {return card;}

    /**
     * Transformer method of {@code NumberOneCard} Class.<br>
     * <b>Pre-Condition:</b> The pawn given must be a currently active pawn.<br>
     * <b>Post-Condition:</b> Moves the pawn one square forward or is used to get out of the
     * Start Square if the given pawn is in there.
     * @class NumberOneCard
     * @param p the pawn about to be moved
     * @param b the board in which the pawn is moved in
     */
    @Override
    public boolean movePawn(Pawn p, Board b) {return false;}
}
