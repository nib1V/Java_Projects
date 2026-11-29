package SorryBoardGame.View;

import SorryBoardGame.Controller.controller;
import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Square.Square;
import SorryBoardGame.View.Components.*;

import javax.swing.*;

public class GameWindow extends JFrame {
    private final controller controller;
    private final FoldButton foldButton;
    private final DeckButton deckButton;
    private final CardButton cardButton;
    private final TextBox textBox;
    private final PlayBoard playBoard;

    /**
     * Constructor of {@code GameWindow}
     * <b>Pre-Condition:</b> The controller of the Game has been initialized.<br>
     * <b>Post-Condition:</b> Initializes a window for the game
     * @class GameWindow
     */
    public GameWindow(controller controller) {
        this.textBox = new TextBox();
        this.playBoard = new PlayBoard(setSquares(controller.getBoard().getSquares()));
        this.cardButton = new CardButton();
        this.deckButton = new DeckButton();
        this.foldButton = new FoldButton();
        this.controller = controller;

        setTitle("Sorry Game!");
        setIconImage(new ImageIcon("SorryBoardGame/Assets/sorryImage.png").getImage());
        setBounds(200, 100, 800, 600);

        addButtons(deckButton, cardButton, foldButton);
        addText(textBox);
        addPane(playBoard);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Pre-Condition:</b> The given buttons are correct.<br>
     * <b>Post-Condition:</b> Adds all the given JButtons to correct spots on the window.
     * @class GameWindow
     * @param deckButton the Deck of the Game
     * @param cardButton the Card that was most recently drawn
     * @param foldButton the Button that changes the turn
     */
    public void addButtons(DeckButton deckButton, CardButton cardButton, FoldButton foldButton) {}

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Pre-Condition:</b> The given textBox is correct.<br>
     * <b>Post-Condition:</b> Adds the textBox to the correct spot on the window.
     * @class GameWindow
     * @param textBox the textBox of the game
     */
    public void addText(TextBox textBox) {}

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Pre-Condition:</b> The given playBoard is correct.<br>
     * <b>Post-Condition:</b> Adds the playBoard to the correct spot on the window.
     * @class GameWindow
     * @param playBoard the Board of the Game
     */
    public void addPane(PlayBoard playBoard) {}

    //This method may be removed and the Squares of the board may be initialized in another way
    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Pre-Condition:</b> The Array of Squares given is from the Board.<br>
     * <b>Post-Condition:</b> Initializes an array of the squares of the board.
     * @class GameWindow
     * @param squares the squares of the board
     */
    public WSquare[][] setSquares(Square[][] squares){
        WSquare[][] sq = new WSquare[Board.BOARD_WIDTH][Board.BOARD_HEIGHT];
        for (int i = 0; i < Board.BOARD_WIDTH; i++) {
            for (int j = 0; j < Board.BOARD_HEIGHT; j++) {
                sq[i][j] = new WSquare(squares[i][j]);
            }
        }
        return sq;
    }

    /**
     * Accessor method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Returns the controller of the Game.
     * @class GameWindow
     */
    public controller getController() {return controller;}
}
