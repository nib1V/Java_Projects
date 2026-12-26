package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;

public class SorryCard implements Card{
    private String card = "SorryBoardGame/Assets/cards/cardSorry.png";

    /**
     * Accessor method of {@code SorryCard} Class.<br>
     * <b>Post-Condition:</b> Returns a path to the image of the front of the card.
     * @class SorryCard
     */
    @Override
    public String getCard() {return card;}

    /**
     * Transformer method of {@code SorryCard} Class.<br>
     * <b>Pre-Condition:</b> The pawn given must be a currently active pawn.<br>
     * <b>Post-Condition:</b> Moves the pawn out of the starting square and swaps it
     * with one of the opponent's pawns if they are not inside a {@code SafetyZoneSquare} in which case
     * the card is ignored same goes if the Player who got this card doesn't have any pawns in their
     * Start Square.
     * @class SorryCard
     * @param p the pawn about to be moved
     * @param b the board in which the pawn is moved in
     */
    @Override
    public boolean movePawn(Pawn p, Board b) {return false;}
}
