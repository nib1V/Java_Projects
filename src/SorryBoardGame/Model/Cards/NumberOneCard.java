package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.EndSlideSquare;
import SorryBoardGame.Model.Square.Square;
import SorryBoardGame.Model.Square.StartSquare;

import static SorryBoardGame.Model.Resources.RED;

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
    public boolean movePawn(Pawn p, Board b) {
        boolean flag = false;

        Player player;
        if (b.getPlayers()[0].getPawn(0) == p || b.getPlayers()[0].getPawn(1) == p) player = b.getPlayers()[0];
        else player = b.getPlayers()[1];

        if (p.getStatus()){
            Square oldSquare = p.getCurrSquare();
            flag = p.setPosition(1);
            CheckMove(p, b, flag, player, oldSquare);
        }
        else {
            flag = MoveFromStart(p, b, false, player);
        }
        return flag;
    }

    static boolean MoveFromStart(Pawn p, Board b, boolean flag, Player player) {
        if (b.getStart(player).hasPawn()){
            EndSlideSquare start;
            if (player.getColor() == RED)
                start = (EndSlideSquare) b.getSquares()[0][4];
            else
                start = (EndSlideSquare) b.getSquares()[15][11];

            //Why am I even getting a tempPawn here when I already know which pawn I am going to move
            //Pawn tempPawn = b.getStart(player).getPawn();       //Here you have to fix getting and removing pawns from the start
            StartSquare tempSquare = (StartSquare) p.getCurrSquare();
            tempSquare.setHasPawn(false);         //Doesn't really do anything always
//                tempSquare.removePawn(tempPawn);
            p.setCurrSquare(start);
            start.setPawn(p, b);
            if (player.getColor() == RED)
                p.setExactPosition(5);
            else
                p.setExactPosition(35);

            p.setStatus(true);
            flag = true;
        }
        return flag;
    }

    static void CheckMove(Pawn p, Board b, boolean flag, Player player, Square oldSquare) {
        if (flag){
            oldSquare.setHasPawn(false);
            //oldSquare.setPawn(null, b);       Maybe giving null to the old square
            boolean safe = true;
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 16; j++) {
                    if (b.getSquares()[i][j].getPosition() == p.getPosition()){
                        b.getSquares()[i][j].setPawn(p, b);
                        //b.getSquares()[i][j].setHasPawn(true);      //Should be done by the square
                        p.setCurrSquare(b.getSquares()[i][j]);
                        safe = false;
                    }
                }
            }
            if (safe){                              //Checking in the safeZone if position not found in normal squares
                for (int i = 0; i < 5; i++) {
                    if (player.getColor() == RED){
                        if (b.getRedSafetyZoneSquares()[i].getPosition() == p.getPosition()){
                            b.getRedSafetyZoneSquares()[i].setPawn(p, b);
                            //b.getSquares()[i][j].setHasPawn(true);      //Should be done by the square
                            p.setCurrSquare(b.getRedSafetyZoneSquares()[i]);
                        }
                    }
                    else{
                        if (b.getYellowSafetyZoneSquares()[i].getPosition() == p.getPosition()){
                            b.getYellowSafetyZoneSquares()[i].setPawn(p, b);
                            //b.getSquares()[i][j].setHasPawn(true);      //Should be done by the square
                            p.setCurrSquare(b.getYellowSafetyZoneSquares()[i]);
                        }
                    }
                }
                if (p.getPosition() == 66){         //Checking in Home Square
                    if (player.getColor() == RED){
                        b.getRedHomeSquare().setPawn(p, b);
                        p.setCurrSquare(b.getRedHomeSquare());
                    }
                    else {
                        b.getYellowHomeSquare().setPawn(p, b);
                        p.setCurrSquare(b.getYellowHomeSquare());
                    }
                }
            }
        }
    }
}
