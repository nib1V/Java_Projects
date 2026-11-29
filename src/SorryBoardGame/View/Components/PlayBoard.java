package SorryBoardGame.View.Components;

import javax.swing.*;

public class PlayBoard extends JLayeredPane{
    private final WSquare[][] squares;
    private final WHomeSquare[] homeSquares;
    private final WStartSquare[] startSquares;
    private final WPawn[] pawns;

    /**
     * Constructor of the {@code PlayBoard} Class.<br>
     * <b>Pre-Condition:</b> The given array of squares is correct.
     * <b>Post-Condition:</b> Initializes the main graphic of the GameWindow.
     */
    public PlayBoard(WSquare[][] squares, WStartSquare[] startSquares,
                     WHomeSquare[] homeSquares, WPawn[] pawns){
        super();
        this.squares = squares;
        this.startSquares = startSquares;
        this.homeSquares = homeSquares;
        this.pawns = pawns;

        addSquares();
        addStarts();
        addHomes();
        addPawns();
    }

    /**
     * Transformer method of {@code PlayBoard} Class.<br>
     * <b>Post-Condition:</b> Adds the squares of the board to the pane accordingly.
     * @class PlayBoard
     */
    public void addSquares() {}

    /**
     * Transformer method of {@code PlayBoard} Class.<br>
     * <b>Post-Condition:</b> Adds the start squares of the board to the pane accordingly.
     * @class PlayBoard
     */
    public void addStarts() {}

    /**
     * Transformer method of {@code PlayBoard} Class.<br>
     * <b>Post-Condition:</b> Adds the home squares of the board to the pane accordingly.
     * @class PlayBoard
     */
    public void addHomes() {}

    /**
     * Transformer method of {@code PlayBoard} Class.<br>
     * <b>Post-Condition:</b> Adds the pawns of the board to the pane accordingly.
     * @class PlayBoard
     */
    public void addPawns() {}
}
