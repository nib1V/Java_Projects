package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.HomeSquare;
import SorryBoardGame.Model.Square.SafetyZoneSquare;
import SorryBoardGame.Model.Square.Square;
import SorryBoardGame.Model.Square.StartSquare;

import static SorryBoardGame.Model.Resources.RED;

public class SorryCard implements Card{
    private String card = "SorryBoardGame/Assets/cards/cardSorry.png";
    private int choice;

    /**
     * Accessor method of {@code SorryCard} Class.<br>
     * <b>Post-Condition:</b> Returns a path to the image of the front of the card.
     * @class SorryCard
     */
    @Override
    public String getCard() {return card;}

    /**
     * Accessor method of {@code SorryCard} Class.<br>
     * <b>Pre-Condition:</b> The Choice was already set by the controller.<br>
     * <b>Post-Condition:</b> Returns choice of the user.
     * @class SorryCard
     */
    public int getChoice() {return choice;}

    /**
     * Transformer method of {@code SorryCard} Class.<br>
     * <b>Pre-Condition:</b> The Choice must have been given from the user on the controller class.<br>
     * <b>Post-Condition:</b> Sets the choice.
     * @class SorryCard
     * @param choice the choice for which one of the two opposition pawns the sorryCard will take
     */
    public void setChoice(int choice) {this.choice = choice;}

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
        if (op1 || op2){
            if (!p.getStatus() && !(p.getCurrSquare() instanceof HomeSquare)){
                //Maybe something here is wrong
                if (b.getPlayers()[0].getPawn(0) == p || b.getPlayers()[0].getPawn(1) == p) opposition = b.getPlayers()[1];
                else opposition = b.getPlayers()[0];

                Pawn opPawn = opposition.getPawn(getChoice());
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
                StartSquare temp = (StartSquare) p.getCurrSquare();
                temp.removePawn(p);
                p.setCurrSquare(newSquare);
                newSquare.setPawn(p, b);
                newSquare.setHasPawn(true);
                p.setStatus(true);
                flag = true;
            }
        }
        return flag;
    }
}
