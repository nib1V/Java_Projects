package SorryBoardGame.View.Components;

import SorryBoardGame.Controller.controller;
import javax.swing.*;

public class PlayBoard extends JLayeredPane{
    private final WSquare[][] squares;
    private final WHomeSquare[] homeSquares;
    private final WStartSquare[] startSquares;
    private final WSafetyZoneSquare[] safetyZoneSquares;
    private final WPawn[] pawns;
    private final controller controller;
    /**
     * Constructor of the {@code PlayBoard} Class.<br>
     * <b>Pre-Condition:</b> The given array of squares is correct.
     * <b>Post-Condition:</b> Initializes the main graphic of the GameWindow.
     */
    public PlayBoard(controller controller, WSquare[][] squares, WStartSquare[] startSquares,
                     WHomeSquare[] homeSquares, WSafetyZoneSquare[] safetyZoneSquares, WPawn[] pawns){
        super();
        this.squares = squares;
        this.startSquares = startSquares;
        this.homeSquares = homeSquares;
        this.safetyZoneSquares = safetyZoneSquares;
        this.pawns = pawns;
        this.controller = controller;

        addSquares();
        addStarts();
        addHomes();
        addPawns();
        addSafetyZones();
    }

    /**
     * Transformer method of {@code PlayBoard} Class.<br>
     * <b>Post-Condition:</b> Adds the squares of the board to the pane accordingly.
     * @class PlayBoard
     */
    public void addSquares() {}

    /**
     * Transformer method of {@code PlayBoard} Class.<br>
     * <b>Post-Condition:</b> Adds the safety zone squares of the board to the pane accordingly.
     * @class PlayBoard
     */
    public void addSafetyZones(){}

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
