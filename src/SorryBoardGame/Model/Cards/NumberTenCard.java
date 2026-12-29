package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.Square;

public class NumberTenCard extends NumberCard{
    private String card = "SorryBoardGame/Assets/cards/card10.png";
    private int choice;

    /**
     * Constructor of {@code NumberTenCard} Class.<br>
     * <b>Post-Condition:</b> Initializes a NumberCard with the value(=10).
     * @class NumberTenCard
     */
    public NumberTenCard(){super(10);}

    /**
     * Accessor method of {@code NumberTenCard} Class.<br>
     * <b>Pre-Condition:</b> The Choice was already set by the controller.<br>
     * <b>Post-Condition:</b> Returns choice of the user.
     * @class NumberTenCard
     */
    public int getChoice() {return choice;}

    /**
     * Transformer method of {@code NumberTenCard} Class.<br>
     * <b>Pre-Condition:</b> The Choice must have been given from the user on the controller class.<br>
     * <b>Post-Condition:</b> Sets the choice.
     * @class NumberTenCard
     * @param choice the choice for which of the two possible moves is going to be made
     */
    public void setChoice(int choice) {this.choice = choice;}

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
    public boolean movePawn(Pawn p, Board b) {
        boolean flag = false;

        Player player;
        if (b.getPlayers()[0].getPawn(0) == p || b.getPlayers()[0].getPawn(1) == p) player = b.getPlayers()[0];
        else player = b.getPlayers()[1];

        if (p.getStatus()){
            Square oldSquare = p.getCurrSquare();
            if (getChoice() == 0)      //Move 10 forward
                flag = p.setPosition(10, b);
            else                       //Move 1 backward
                flag = p.setPosition(-1, b);
            NumberOneCard.CheckMove(p, b, flag, player, oldSquare);
        }

        return flag;
    }
}
