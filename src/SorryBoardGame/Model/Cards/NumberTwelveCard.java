package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.Square;

public class NumberTwelveCard extends NumberCard{
    private String card = "SorryBoardGame/Assets/cards/card12.png";

    /**
     * Constructor of {@code NumberTwelveCard} Class.<br>
     * <b>Post-Condition:</b> Initializes a NumberCard with the value(=12).
     * @class NumberTwelveCard
     */
    public NumberTwelveCard(){super(12);}

    /**
     * Accessor method of {@code NumberTwelveCard} Class.<br>
     * <b>Post-Condition:</b> Returns a path to the image of the front of the card.
     * @class NumberTwelveCard
     */
    @Override
    public String getCard() {return card;}

    /**
     * Transformer method of {@code NumberTwelveCard} Class.<br>
     * <b>Pre-Condition:</b> The pawn given must be a currently active pawn.<br>
     * <b>Post-Condition:</b> Moves the pawn 12 squares forward or makes the player draw one card.
     * @class NumberTwelveCard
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
            flag = p.setPosition(12);
            NumberOneCard.CheckMove(p, b, flag, player, oldSquare);
        }
        else {
            flag = NumberOneCard.MoveFromStart(p, b, false, player);
        }
        return flag;
    }
}
