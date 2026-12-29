package SorryBoardGame.Model.Cards;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.EndSlideSquare;
import SorryBoardGame.Model.Square.HomeSquare;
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
        boolean flag;

        Player player;
        if (b.getPlayers()[0].getPawn(0) == p || b.getPlayers()[0].getPawn(1) == p) player = b.getPlayers()[0];
        else player = b.getPlayers()[1];

        if (p.getStatus() || p.getCurrSquare() instanceof HomeSquare){
            Square oldSquare = p.getCurrSquare();
            flag = p.setPosition(1, b);
            CheckMove(p, b, flag, player, oldSquare);
        }
        else {
            flag = MoveFromStart(p, b, false, player);
        }
        return flag;
    }

    /**
     * Observer method of class {@code NumberOneCard}.<br>
     * <b>Pre-Condition:</b> The correct pawn, board and player were given.
     * <b>Post-Condition:</b> Calculates the move from the startSquare and makes the move if possible.
     * Returns a boolean value on whether the move was successful or not.
     * @class NumberOneCard
     * @param p the Pawn that is going to be moved from the start
     * @param b the Board on which the move is going to be made
     * @param player the player whose pawn is going to be moved
     */
    static boolean MoveFromStart(Pawn p, Board b, boolean flag, Player player) {
        if (b.getStart(player).hasPawn()){
            EndSlideSquare start;
            if (player.getColor() == RED)
                start = (EndSlideSquare) b.getSquares()[0][4];
            else
                start = (EndSlideSquare) b.getSquares()[15][11];

            StartSquare tempSquare = (StartSquare) p.getCurrSquare();
            tempSquare.setHasPawn(false);         //Doesn't really do anything always
            if (p == player.getPawn(0) || p == player.getPawn(1))
                tempSquare.removePawn(p);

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

    /**
     * Observer method of class {@code NumberOneCard}.<br>
     * <b>Pre-Condition:</b> The correct pawn, board, flag, player and square were given.
     * <b>Post-Condition:</b> Calculates the move from any square to any other square based
     * on the card and makes it if possible
     * @class NumberOneCard
     * @param p the Pawn that is going to be moved
     * @param b the Board on which the move is going to be made
     * @param player the player whose pawn is going to be moved
     * @param flag a boolean value that tells CheckMove to try or not to move the pawn based on previous checks
     * @param oldSquare the oldSquare of the pawn
     */
    static void CheckMove(Pawn p, Board b, boolean flag, Player player, Square oldSquare) {
        if (flag){
            oldSquare.setHasPawn(false);
            //Maybe I have to remove the pawn here
            //oldSquare.setPawn(null, b);       Maybe giving null to the old square
            boolean safe = true;
            for (int i = 0; i < 16; i++) {
                for (int j = 0; j < 16; j++) {
                    if (b.getSquares()[i][j].getPosition() == p.getPosition()){
                        b.getSquares()[i][j].setPawn(p, b);
                        p.setCurrSquare(b.getSquares()[i][j]);
                        safe = false;
                        break;
                    }
                }
            }
            if (safe){                              //Checking in the safeZone if position not found in normal squares
                for (int i = 0; i < 5; i++) {
                    if (player.getColor() == RED){
                        if (b.getRedSafetyZoneSquares()[i].getPosition() == p.getPosition()){
                            b.getRedSafetyZoneSquares()[i].setPawn(p, b);
                            p.setCurrSquare(b.getRedSafetyZoneSquares()[i]);
                        }
                    }
                    else{
                        if (b.getYellowSafetyZoneSquares()[i].getPosition() == p.getPosition()){
                            b.getYellowSafetyZoneSquares()[i].setPawn(p, b);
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
