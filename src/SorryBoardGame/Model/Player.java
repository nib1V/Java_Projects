package SorryBoardGame.Model;

import static SorryBoardGame.Model.Resources.RED;

public class Player{
    private String name;
    private Pawn[] pawns = new Pawn[2];
    private boolean myTurn;
    private int color;

    /**
     * Constructor of {@code Player} Class.<br>
     * <b>Pre-Condition:</b> The given parameters are correct.<br>
     * <b>Post-Condition:</b> Creates a new Player.
     * @param name the name of the player
     * @param color the color of the player
     * @param board the board the player is playing on
     * @class Player
     */
    public Player(String name, int color, Board board) {
        if (color == RED){
            pawns[0] = new Pawn(color, board.getRedStart(), "Pawn1", 3);
            pawns[1] = new Pawn(color, board.getRedStart(), "Pawn2", 3);
        }
        else{
            pawns[0] = new Pawn(color, board.getYellowStart(), "Pawn1", 33);
            pawns[1] = new Pawn(color, board.getYellowStart(), "Pawn2", 33);
        }
        this.name = name;
        this.color = color;
    }

    /**
     * Transformer Method of {@code Player} Class.<br>
     * <b>Pre-Condition:</b> The given color must be {@code YELLOW}(=1) or {@code RED}(=2).<br>
     * <b>Post-Condition:</b> Updates the color of the Player correctly.
     * @class Player
     * @param color the new color of the player
     */
    public void setColor(int color){this.color = color;}

    /**
     * Accessor Method of {@code Player} Class.<br>
     * <b>Post-Condition:</b> Returns the color of the {@code Player}.
     * @class Player
     */
    public int getColor(){return color;}

    /**
     * Accessor Method of {@code Player} Class.<br>
     * <b>Post-Condition:</b> Returns the name of the {@code Player}.
     * @class Player
     */
    public String getName(){return name;}

    /**
     * Transformer Method of {@code Player} Class.<br>
     * <b>Pre-Condition:</b> The given name is correct.<br>
     * <b>Post-Condition:</b> Updates the name of the Player correctly.
     * @class Player
     * @param name the new name of the Player
     */
    public void setName(String name){this.name = name;}

    /**
     * Accessor method of {@code Player} Class.<br>
     * <b>Pre-Condition:</b> The given parameter {@code number} must be 0 or 1,
     * otherwise {@code IndexOutOfBoundsException} is thrown.<br>
     * <b>Post-Condition:</b> Must return one of the two Pawns of the {@code Player}.
     * @class Player
     * @param number a number that is going to be used to access the array of the pawns
     * @throws IndexOutOfBoundsException when the pawn that the user wants is not 0 or 1
     */
    public Pawn getPawn(int number) throws IndexOutOfBoundsException {return pawns[number];}

    /**
     * Accessor method of {@code Player} Class.<br>
     * <b>Post-Condition:</b> Returns the array of the two Pawns.
     * @class Player
     */
    public Pawn[] getPawns() {return pawns;}

    /**
     * Observer method of {@code Player} class.<br>
     * <b>Post-Condition:</b> Returns {@code true} or {@code false} if it is the
     * player's turn.
     * @class Player
     */
    public boolean getTurn(){return myTurn;}

    /**
     * Transformer method of {@code Player} Class.<br>
     * <b>Pre-Condition:</b> The given boolean value must be correct so that
     * both players of the game never have the same {@code myTurn} value.<br>
     * <b>Post-Condition:</b> The value of {@code myTurn} is changed.
     * @class Player
     * @param value the updated turn value of the player
     */
    public void setTurn(boolean value){myTurn = value;}
}