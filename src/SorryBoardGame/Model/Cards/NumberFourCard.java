package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.Square;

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
    public boolean movePawn(Pawn p, Board b) {
        boolean flag = false;

        Player player;
        if (b.getPlayers()[0].getPawn(0) == p || b.getPlayers()[0].getPawn(1) == p) player = b.getPlayers()[0];
        else player = b.getPlayers()[1];

        if (p.getStatus()){
            Square oldSquare = p.getCurrSquare();
            flag = p.setPosition(-4, b);
            NumberOneCard.CheckMove(p, b, flag, player, oldSquare);
        }
        return flag;
    }
}
