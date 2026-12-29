package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.HomeSquare;
import SorryBoardGame.Model.Square.SafetyZoneSquare;
import SorryBoardGame.Model.Square.Square;
import SorryBoardGame.Model.Square.StartSquare;

import static SorryBoardGame.Model.Resources.RED;

public class NumberElevenCard extends NumberCard{
    private String card = "SorryBoardGame/Assets/cards/card11.png";
    private int choice;
    private int pawnChoice;

    /**
     * Constructor of {@code NumberEleventCard} Class.<br>
     * <b>Post-Condition:</b> Initializes a NumberCard with the value(=11).
     * @class NumberElevenCard
     */
    public NumberElevenCard(){super(11);}

    /**
     * Accessor method of {@code NumberElevenCard} Class.<br>
     * <b>Pre-Condition:</b> The Choice was already set by the controller.<br>
     * <b>Post-Condition:</b> Returns choice of the user.
     * @class NumberElevenCard
     */
    public int getChoice() {return choice;}

    /**
     * Transformer method of {@code NumberElevenCard} Class.<br>
     * <b>Pre-Condition:</b> The Choice must have been given from the user on the controller class.<br>
     * <b>Post-Condition:</b> Sets the choice.
     * @class NumberElevenCard
     * @param choice the choice for which of the two possible moves is going to be made
     */
    public void setChoice(int choice) {this.choice = choice;}

    /**
     * Accessor method of {@code NumberElevenCard} Class.<br>
     * <b>Pre-Condition:</b> The pawnChoice was already set by the controller.<br>
     * <b>Post-Condition:</b> Returns the pawnChoice of the user.
     * @class NumberElevenCard
     */
    public int getPawnChoice() {return pawnChoice;}

    /**
     * Transformer method of {@code NumberElevenCard} Class.<br>
     * <b>Pre-Condition:</b> The pawnChoice must have been given from the user on the controller class.<br>
     * <b>Post-Condition:</b> Sets the pawnChoice.
     * @class NumberElevenCard
     * @param pawnChoice the choice for which one of the opponents pawn to take.
     */
    public void setPawnChoice(int pawnChoice) {this.pawnChoice = pawnChoice;}

    /**
     * Accessor method of {@code NumberElevenCard} Class.<br>
     * <b>Post-Condition:</b> Returns a path to the image of the front of the card.
     * @class NumberElevenCard
     */
    @Override
    public String getCard() {return card;}

    /**
     * Transformer method of {@code NumberElevenCard} Class.<br>
     * <b>Pre-Condition:</b> The pawn given must be a currently active pawn.<br>
     * <b>Post-Condition:</b> Moves one Pawn 11 squares forward or switches the position
     * of one of the opponents Pawns with your Pawn of choice.
     * @class NumberElevenCard
     * @param p the pawn about to be moved
     * @param b the board in which the pawn is moved in
     */
    @Override
    public boolean movePawn(Pawn p, Board b) {
        boolean flag = false;
        boolean op1 = false;
        boolean op2 = false;

        Player player;
        if (b.getPlayers()[0].getPawn(0) == p || b.getPlayers()[0].getPawn(1) == p) player = b.getPlayers()[0];
        else player = b.getPlayers()[1];
        Player opposition;

        if (b.getPlayers()[0] == player) {
            opposition = b.getPlayers()[1];
            if (opposition.getPawn(0).getStatus()){
                Square square = opposition.getPawn(0).getCurrSquare();
                if (!((square instanceof SafetyZoneSquare) || (square instanceof HomeSquare) ||
                        square instanceof StartSquare)){
                    op1 = true;
                }
            } else if (opposition.getPawn(1).getStatus()) {
                Square square = opposition.getPawn(1).getCurrSquare();
                if (!((square instanceof SafetyZoneSquare) || (square instanceof HomeSquare) ||
                        square instanceof StartSquare)){
                    op2 = true;
                }
            }
        } else {
            opposition = b.getPlayers()[0];
            if (opposition.getPawn(0).getStatus()){
                Square square = opposition.getPawn(0).getCurrSquare();
                if (!((square instanceof SafetyZoneSquare) || (square instanceof HomeSquare) ||
                        square instanceof StartSquare)){
                    op1 = true;
                }
            } else if (opposition.getPawn(1).getStatus()) {
                Square square = opposition.getPawn(1).getCurrSquare();
                if (!((square instanceof SafetyZoneSquare) || (square instanceof HomeSquare) ||
                        square instanceof StartSquare)){
                    op2 = true;
                }
            }
        }

        if (p.getStatus()){
            Square oldSquare = p.getCurrSquare();
            if (getChoice() == 0){      //Move 11 forward
                flag = p.setPosition(11, b);
                NumberOneCard.CheckMove(p, b, flag, player, oldSquare);
            }
            else if (getChoice() == 1 && !(p.getCurrSquare() instanceof SafetyZoneSquare ||
                    p.getCurrSquare() instanceof HomeSquare) || p.getCurrSquare() instanceof StartSquare){
                if (op1 || op2){
                    //Maybe something here is wrong
                    if (b.getPlayers()[0].getPawn(0) == p || b.getPlayers()[0].getPawn(1) == p) opposition = b.getPlayers()[1];
                    else opposition = b.getPlayers()[0];

                    Pawn opPawn = opposition.getPawn(getPawnChoice());
                    StartSquare start;
                    Square newSquare = opPawn.getCurrSquare();

                    if (p.getColor() == RED)
                        start = b.getYellowStart();
                    else
                        start = b.getRedStart();

                    p.setExactPosition(opPawn.getPosition());
                    start.setPawn(opPawn, b);
                    opPawn.setCurrSquare(start);
                    opPawn.setStatus(false);
                    opPawn.setExactPosition(0);
                    p.setCurrSquare(newSquare);
                    newSquare.setPawn(p, b);
                    p.setStatus(true);          //Not needed here
                    flag = true;
                }
            }

        }

        return flag;
    }
}
