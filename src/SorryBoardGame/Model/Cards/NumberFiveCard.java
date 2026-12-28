package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.Square;

public class NumberFiveCard extends NumberCard{
    private String card = "SorryBoardGame/Assets/cards/card5.png";

    /**
     * Constructor of {@code NumberFiveCard} Class.<br>
     * <b>Post-Condition:</b> Initializes a NumberCard with the value(=5).
     * @class NumberFiveCard
     */
    public NumberFiveCard(){super(5);}

    /**
     * Accessor method of {@code NumberFiveCard} Class.<br>
     * <b>Post-Condition:</b> Returns a path to the image of the front of the card.
     * @class NumberFiveCard
     */
    @Override
    public String getCard() {return card;}

    /**
     * Transformer method of {@code NumberFiveCard} Class.<br>
     * <b>Pre-Condition:</b> The pawn given must be a currently active pawn.<br>
     * <b>Post-Condition:</b> Moves all of the Player's Pawns five squares or moves just one Pawn five
     * squares forward if it's not possible to move all of them.
     * @class NumberFiveCard
     * @param p the pawn about to be moved
     * @param b the board in which the pawn is moved in
     */
    @Override
    public boolean movePawn(Pawn p, Board b) {
        boolean flag;

        Player player;
        if (b.getPlayers()[0].getPawn(0) == p || b.getPlayers()[0].getPawn(1) == p) player = b.getPlayers()[0];
        else player = b.getPlayers()[1];

        if (p.getStatus()){
            Square oldSquare = p.getCurrSquare();
            flag = p.setPosition(5, b);
            NumberOneCard.CheckMove(p, b, flag, player, oldSquare);
            return flag;
        }
        return false;}
}
