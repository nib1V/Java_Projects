package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.Square;

public class NumberSevenCard extends NumberCard{
    private final String card = "SorryBoardGame/Assets/cards/card7.png";
    private int choice;
    /**
     * Constructor of {@code NumberSevenCard} Class.<br>
     * <b>Post-Condition:</b> Initializes a NumberCard with the value(=7).
     * @class NumberSevenCard
     */
    public NumberSevenCard(){super(7);}

    /**
     * Accessor method of {@code NumberSevenCard} Class.<br>
     * <b>Pre-Condition:</b> The Choice was already set by the controller.<br>
     * <b>Post-Condition:</b> Returns choice of the user.
     * @class NumberSevenCard
     */
    public int getChoice() {return choice;}

    /**
     * Transformer method of {@code NumberSevenCard} Class.<br>
     * <b>Pre-Condition:</b> The Choice must have been given from the user on the controller class.<br>
     * <b>Post-Condition:</b> Sets the choice.
     * @class NumberSevenCard
     * @param choice the choice for which of the possible moves is going to be made
     */
    public void setChoice(int choice) {this.choice = choice;}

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
    public boolean movePawn(Pawn p, Board b) {
        boolean flag = false;

        Player player;
        if (b.getPlayers()[0].getPawn(0) == p || b.getPlayers()[0].getPawn(1) == p) player = b.getPlayers()[0];
        else player = b.getPlayers()[1];

        Pawn p1;
        if (player.getPawn(0) == p) p1 = player.getPawn(1);
        else p1 = player.getPawn(0);

        if (p.getStatus()){
            if (getChoice() == 0){          //  7 - 0
                Square oldSquare = p.getCurrSquare();
                flag = p.setPosition(7, b);
                NumberOneCard.CheckMove(p, b, flag, player, oldSquare);
                flag = true;
            }
            else if (getChoice() == 1) {     //  6 - 1
                boolean flag1 = false;
                Square oldSquare1 = p.getCurrSquare();
                Square oldSquare2 = p1.getCurrSquare();

                flag = p.setPosition(6, b);
                flag1 = p1.setPosition(1, b);

                NumberOneCard.CheckMove(p, b, flag, player, oldSquare1);
                NumberOneCard.CheckMove(p1, b, flag1, player, oldSquare2);

                flag = true;
            }
            else if (getChoice() == 2) {    //  5 - 2
                boolean flag1 = false;
                Square oldSquare1 = p.getCurrSquare();
                Square oldSquare2 = p1.getCurrSquare();

                flag = p.setPosition(5, b);
                flag1 = p1.setPosition(2, b);

                NumberOneCard.CheckMove(p, b, flag, player, oldSquare1);
                NumberOneCard.CheckMove(p1, b, flag1, player, oldSquare2);

                flag = true;
            }
            else {                          //  4 - 3
                boolean flag1 = false;
                Square oldSquare1 = p.getCurrSquare();
                Square oldSquare2 = p1.getCurrSquare();

                flag = p.setPosition(4, b);
                flag1 = p1.setPosition(3, b);

                NumberOneCard.CheckMove(p, b, flag, player, oldSquare1);
                NumberOneCard.CheckMove(p1, b, flag1, player, oldSquare2);

                flag = true;
            }
        }

        return flag;
    }
}
