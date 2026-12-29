package SorryBoardGame.Model;

import SorryBoardGame.Model.Square.Square;

import static SorryBoardGame.Model.Resources.RED;

public class Pawn {
    private boolean isActive;
    private int color;
    private Square currSquare;
    private final String name;
    private int position = 0;       //The start square
    private final int safetyPosition;     //The square to enter the safety zone

    /**
     * Constructor of {@code Pawn} Class.<br>
     * <b>Pre-Condition:</b> The given square is a Starting Square.<br>
     * <b>Post-Condition:</b> Creates an instance of a pawn.
     * @param color
     * @param start
     * @class Pawn
     */
    public Pawn(int color, Square start, String name, int safetyPosition){
        this.safetyPosition = safetyPosition;
        this.color = color;
        this.currSquare = start;
        this.name = name;
        this.isActive = false;
    }

    /**
     * Accessor Method of {@code Pawn} Class.<br>
     * <b>Post-Condition:</b> Returns the Current position of the {@code Pawn}.
     * @class Pawn
     */
    public int getPosition() {return position;}

    /**
     * Transformer Method of {@code Pawn} Class.<br>
     * <b>Pre-Condition:</b> The given position must be correct according to the state of the game.<br>
     * <b>Post-Condition:</b> Updates the position of the Pawn correctly.
     * @class Pawn
     * @param position the new position of the pawn
     */
    public void setExactPosition(int position){this.position = position;}

    /**
     * Transformer Method of {@code Pawn} Class.<br>
     * <b>Pre-Condition:</b> The given offset must be correct according to the card the player drew.<br>
     * <b>Post-Condition:</b> Updates the position of the Pawn correctly.
     * @class Pawn
     * @param offset the amount of travel the pawn has to do
     * @param board the board of the game on which the pawn is going to be moving
     */
    public boolean setPosition(int offset, Board board) {
        boolean flag = false;               //If the move is possible
        int oldPosition = position;
        if (offset > 0){
            for(int i = 0; i < offset; i++){
                if (position + 1 == 61){
                    position = 1;
                    flag = true;
                }
                else if (position + 1 < 61){
                    if (position == getSafetyPosition()){
                        position = 61;
                    }
                    else {
                        position++;
                    }
                    flag = true;
                }
                else if(position + 1 <= 66){
                    position++;
                    flag = true;
                }
                else
                    flag = false;
            }
        }
        else {                      //If the offset is negative
            for(int i = 0; i > offset; i--){
                if (position == 61){
                    position = getSafetyPosition();
                }
                else if (position - 1 == 0){
                    position = 60;
                    flag = true;
                }
                else if (position - 1 > 0){
                    position--;
                    flag = true;
                }
                else
                    flag = false;
                //I think something is wrong here when calculating backwards movement
                //Check if anything else is needed here
            }
        }

        if (!flag){
            position = oldPosition;
            return false;
        }

//        if (position == 66)         //If you have reached the end then the pawn must no longer be accessible
//            setStatus(false);

        //Checking collision with friendly pawn
        boolean safe = true;
        for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 16; j++) {
                if (board.getSquares()[i][j].getPosition() == getPosition() && board.getSquares()[i][j].hasPawn()){
                    if (board.getSquares()[i][j].getPawn().getColor() == getColor()) {
                        flag = false;
                        safe = false;
                    }
                    break;
                }
            }
        }
        if (safe)                              //Checking in the safeZone if position not found in normal squares
            for (int i = 0; i < 5; i++)
                if (getColor() == RED)
                    if (board.getRedSafetyZoneSquares()[i].getPosition() == getPosition() && board.getRedSafetyZoneSquares()[i].hasPawn())
                        flag = false;
                else
                    if (board.getYellowSafetyZoneSquares()[i].getPosition() == getPosition() && board.getYellowSafetyZoneSquares()[i].hasPawn())
                        flag = false;

        return flag;
    }

    /**
     * Accessor Method of {@code Pawn} Class.<br>
     * <b>Post-Condition:</b> Returns the Safety position of the {@code Pawn}.
     * @class Pawn
     */
    public int getSafetyPosition(){return safetyPosition;}

    /**
     * Transformer Method of {@code Pawn} Class.<br>
     * <b>Pre-Condition:</b> The given square is a square the pawn actually goes to.<br>
     * <b>Post-Condition:</b> Changes the Current Square of the {@code Pawn} and of the Pawn that
     * the given square has.
     * @class Pawn
     * @param square
     */
    public void setCurrSquare(Square square) {this.currSquare = square;}

    /**
     * Accessor Method of {@code Pawn} Class.<br>
     * <b>Post-Condition:</b> Returns the Current Square of the {@code Pawn}.
     * @class Pawn
     */
    public Square getCurrSquare() {return currSquare;}

    /**
     * Transformer Method of {@code Pawn} Class.<br>
     * <b>Pre-Condition:</b> The given color must be {@code YELLOW}(=1) or {@code RED}(=2).<br>
     * <b>Post-Condition:</b> Updates the color of the Pawn correctly.
     * @class Pawn
     * @param color
     */
    public void setColor(int color) {this.color = color;}

    /**
     * Accessor Method of {@code Pawn} Class.<br>
     * <b>Post-Condition:</b> Returns the color of the {@code Pawn}.
     * @class Pawn
     */
    public int getColor() {return color;}

    /**
     * Accessor Method of {@code Pawn} Class.<br>
     * <b>Post-Condition:</b> Returns the name of the {@code Pawn}.
     * @class Pawn
     */
    public String getName(){return name;}

    /**
     * Transformer Method of {@code Pawn} Class.<br>
     * <b>Pre-Condition:</b> The given status corresponds with the current state of the game.<br>
     * <b>Post-Condition:</b> Changes the status of the Pawn.
     * @class Pawn
     * @param status
     */
    public void setStatus(boolean status){this.isActive = status;}

    /**
     * Accessor Method of {@code Pawn} Class.<br>
     * <b>Post-Condition:</b> Returns the Current State of the {@code Pawn}.
     * @class Pawn
     */
    public boolean getStatus() {return isActive;}
}
