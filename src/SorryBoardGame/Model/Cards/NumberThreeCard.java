package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.Square;

public class NumberThreeCard extends NumberCard{
    private String card = "SorryBoardGame/Assets/cards/card3.png";

    /**
     * Constructor of {@code NumberThreeCard} Class.<br>
     * <b>Post-Condition:</b> Initializes a NumberCard with the value(=3).
     * @class NumberThreeCard
     */
    public NumberThreeCard(){super(3);}

    /**
     * Accessor method of {@code NumberThreeCard} Class.<br>
     * <b>Post-Condition:</b> Returns a path to the image of the front of the card.
     * @class NumberThreeCard
     */
    @Override
    public String getCard() {return card;}

    /**
     * Transformer method of {@code NumberThreeCard} Class.<br>
     * <b>Pre-Condition:</b> The pawn given must be a currently active pawn.<br>
     * <b>Post-Condition:</b> Moves all the pawns of the player 3 squares each or just
     * moves one of them 3 squares if it's not possible to move all.
     * @class NumberThreeCard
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
            flag = p.setPosition(3, b);
            NumberOneCard.CheckMove(p, b, flag, player, oldSquare);
            return flag;
        }
        return false;
    }
}
