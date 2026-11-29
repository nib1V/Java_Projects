package SorryBoardGame.View.Components;

import javax.swing.*;

public class PlayBoard extends JLayeredPane{
    private final WSquare[][] squares;
    private final WHomeSquare[] homeSquares = new WHomeSquare[2];
    private final WStartSquare[] startSquares = new WStartSquare[2];

    /**
     * Constructor of the {@code PlayBoard} Class.<br>
     * <b>Pre-Condition:</b> The given array of squares is correct.
     * <b>Post-Condition:</b> Initializes the main graphic of the GameWindow.
     */
    public PlayBoard(WSquare[][] squares){
        super();
        this.squares = squares;
    }
}
