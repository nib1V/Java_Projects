package SorryBoardGame.View;

import SorryBoardGame.Controller.controller;
import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Square.Square;
import SorryBoardGame.View.Components.*;
import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame {
    private final controller controller;
    private final FoldButton foldButton;
    private final DeckButton deckButton;
    private final CardButton cardButton;
    private final TextBox textBox;
    private final PlayBoard playBoard;

    /**
     * Constructor of {@code GameWindow}
     * <b>Pre-Condition:</b> The controller of the Game must be correct.<br>
     * <b>Post-Condition:</b> Initializes a window for the game
     * @class GameWindow
     */
    public GameWindow(controller controller) {
        this.controller = controller;
        this.textBox = new TextBox(controller);
        this.playBoard = new PlayBoard(controller, getSquares(), getStartSquares(),
                                       getHomeSquares(), getSafetyZone(), getPawns());
        this.cardButton = new CardButton(controller);
        this.deckButton = new DeckButton(controller);
        this.foldButton = new FoldButton(controller);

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
     * Transformer method of {@code GmaeWindow} Class.<br>
     * <b>Post-Condition:</b> Repaints and Revalidates the window after
     * removing and adding the essential components from the change.
     */
    public void updateWindow(){}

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
     */
    public WSquare[][] getSquares(){
        Square[][] squares = controller.getBoard().getSquares();
        WSquare[][] sq = new WSquare[Board.BOARD_WIDTH][Board.BOARD_HEIGHT];
        for (int i = 0; i < Board.BOARD_WIDTH; i++) {
            for (int j = 0; j < Board.BOARD_HEIGHT; j++) {
                sq[i][j] = new WSquare(squares[i][j]);
            }
        }
        return sq;
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Initializes an array of the start squares of the board.
     * @class GameWindow
     */
    public WStartSquare[] getStartSquares(){
        WStartSquare[] startSquares = new WStartSquare[2];
        assert controller != null;
        startSquares[0] = new WStartSquare(controller.getPlayers()[0].getColor());
        startSquares[1] = new WStartSquare(controller.getPlayers()[1].getColor());
        return startSquares;
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Initializes an array of the home squares of the board.
     * @class GameWindow
     */
    public WHomeSquare[] getHomeSquares(){
        WHomeSquare[] homeSquares = new WHomeSquare[2];
        assert controller != null;
        homeSquares[0] = new WHomeSquare(controller.getPlayers()[0].getColor());
        homeSquares[1] = new WHomeSquare(controller.getPlayers()[1].getColor());
        return homeSquares;
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Initializes an array of the safetyZone squares of the board.
     * @class GameWindow
     */
    public WSafetyZoneSquare[] getSafetyZone(){
        WSafetyZoneSquare[] safeties = new WSafetyZoneSquare[10];
        for (int i = 0; i < 10; i++){
            int Color;
            if(i < 5)
                Color = controller.getPlayers()[0].getColor();
            else
                Color =  controller.getPlayers()[1].getColor();
            safeties[i] = new WSafetyZoneSquare(Color);
        }
        return safeties;
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Initializes an array of the pawns of the board.
     * @class GameWindow
     */
    public WPawn[] getPawns() {
        WPawn[] pawns = new WPawn[4];
        assert controller != null;
        pawns[0] = new WPawn(controller.getPlayers()[0].getPawn(0));
        pawns[1] = new WPawn(controller.getPlayers()[0].getPawn(1));
        pawns[2] = new WPawn(controller.getPlayers()[1].getPawn(0));
        pawns[3] = new WPawn(controller.getPlayers()[1].getPawn(1));
        return pawns;
    }

    /**
     * Accessor method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Returns the controller of the Game.
     * @class GameWindow
     */
    public controller getController() {return controller;}

    /**
     * Accessor method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Returns the card button of the Game.
     * @class GameWindow
     */
    public CardButton getCardButton() {return cardButton;}

    /**
     * Accessor method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Returns the deck button of the Game.
     * @class GameWindow
     */
    public DeckButton getDeckButton() {return deckButton;}

    /**
     * Accessor method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Returns the fold button of the Game.
     * @class GameWindow
     */
    public FoldButton getFoldButton() {return foldButton;}

    /**
     * Accessor method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Returns the playboard pane of the Game.
     * @class GameWindow
     */
    public PlayBoard getPlayBoard() {return playBoard;}

    /**
     * Accessor method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Returns the textbox of the Game.
     * @class GameWindow
     */
    public TextBox getTextBox() {return textBox;}
}
