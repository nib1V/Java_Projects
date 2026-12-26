package SorryBoardGame.View;

import SorryBoardGame.Controller.controller;
import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Cards.Card;
import SorryBoardGame.Model.Square.SafetyZoneSquare;
import SorryBoardGame.Model.Square.Square;
import SorryBoardGame.View.Components.*;
import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class GameWindow extends JFrame {
    private final controller controller;
    private final FoldButton foldButton;
    private final DeckButton deckButton;
    private final CardButton cardButton;
    private final TextBox textBox;
    private PlayBoard playBoard;
    private final JLayeredPane layeredPane;
    private final ClassLoader cldr;
    private final WPawn[] pawns;
    private final JPanel front;
    private final JPanel play;

    /**
     * Constructor of {@code GameWindow}
     * <b>Pre-Condition:</b> The controller of the Game must be correct.<br>
     * <b>Post-Condition:</b> Initializes a window for the game
     * @class GameWindow
     */
    public GameWindow(controller controller){
        this.cldr = this.getClass().getClassLoader();
        this.controller = controller;
        this.textBox = new TextBox(controller);
        this.pawns = getPawns();

        this.playBoard = new PlayBoard(controller, getSquares(), getStartSquares(),
                                       getHomeSquares(), getSafetyZone(), pawns, cldr);
        this.cardButton = new CardButton(controller, cldr);
        this.deckButton = new DeckButton(controller, cldr);
        this.foldButton = new FoldButton(controller);
        this.layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(1024, 768));

        //Setting the background
        JPanel back = new JPanel();
        URL imageURL = cldr.getResource("SorryBoardGame/Assets/background.png");
        assert imageURL != null;
        Image image = new ImageIcon(imageURL).getImage();
        JLabel label = new JLabel(new ImageIcon(image));
        back.add(label);
        back.setBounds(0, 0, 1024, 768);

        //Setting the GUI of the window
        front = new JPanel(null);
        front.setOpaque(false);
        front.setBounds(700, 0, 300, 768);

        play = new JPanel(new BorderLayout());
        play.setOpaque(false);
        play.setBounds(0, 0, 694, 740);

        layeredPane.add(back, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(front, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(play, JLayeredPane.PALETTE_LAYER);

        JLabel text1 = new JLabel("Receive Card");
        JLabel text2 = new JLabel("Current Card");
        text1.setOpaque(false);
        text2.setOpaque(false);
        text1.setBounds(30, 370, 120, 10);
        text2.setBounds(170, 370, 120, 10);
        text1.setHorizontalAlignment(SwingConstants.CENTER);
        text2.setHorizontalAlignment(SwingConstants.CENTER);
        text1.setFont(new Font("Arial Black", Font.BOLD, 12));
        text2.setFont(new Font("Arial Black", Font.BOLD, 12));

        front.add(text1);
        front.add(text2);
        front.add(deckButton);
        front.add(cardButton);
        front.add(foldButton);
        front.add(textBox);

        playBoard.setVisible(true);
        play.add(playBoard, BorderLayout.CENTER);

        setTitle("Sorry Game!");
        imageURL = cldr.getResource("SorryBoardGame/Assets/sorryImage.png");
        assert imageURL != null;
        image = new ImageIcon(imageURL).getImage();
        setIconImage(new ImageIcon(image).getImage());
        setBounds(200, 100, 1024, 768);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setResizable(false);
        layeredPane.revalidate();
        layeredPane.repaint();
        add(layeredPane);
        pack();
    }

    public void updateCard(Card c) {
        cardButton.setCard(c);
        front.revalidate();
        front.repaint();
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    public void disposeCard(){
        cardButton.setVisible(false);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Repaints and Revalidates the window after
     * removing and adding the essential components from the change.
     */
    public void updateWindow(){
        play.removeAll();
        playBoard = new PlayBoard(controller, getSquares(), getStartSquares(),
                getHomeSquares(), getSafetyZone(), pawns, cldr);
        play.add(playBoard);
        play.revalidate();
        play.repaint();
        front.revalidate();
        front.repaint();
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Pre-Condition:</b> The given textBox is correct.<br>
     * <b>Post-Condition:</b> Adds the textBox to the correct spot on the window.
     * @class GameWindow
     * @param turn the turn of a given player
     * @param cardsRemaining the cardsRemaining on the Deck
     */
    public void updateText(String turn, String cardsRemaining) {
        textBox.addText(turn, cardsRemaining);
        front.revalidate();
        front.repaint();
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Pre-Condition:</b> The given playBoard is correct.<br>
     * <b>Post-Condition:</b> Adds the playBoard to the correct spot on the window.
     * @class GameWindow
     * @param playBoard the Board of the Game
     */
    public void updatePane(PlayBoard playBoard) {

    }

    //This method may be removed and the Squares of the board may be initialized in another way
    /**
     * Accessor method of {@code GameWindow} Class.<br>
     * <b>Pre-Condition:</b> The Array of Squares given is from the Board.<br>
     * <b>Post-Condition:</b> Initializes an array of the squares of the board.
     * @class GameWindow
     */
    public WSquare[][] getSquares(){
        Square[][] squares = controller.getBoard().getSquares();
        WSquare[][] sq = new WSquare[Board.BOARD_WIDTH][Board.BOARD_HEIGHT];
        for (int i = 0; i < Board.BOARD_WIDTH; i++) {
            for (int j = 0; j < Board.BOARD_HEIGHT; j++) {
                sq[i][j] = new WSquare(squares[i][j], cldr);
                if (i != 0 && j != 0 && j != 15 && i != 15)
                    sq[i][j].setVisible(false);
            }
        }
        return sq;
    }

    /**
     * Accessor method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Initializes an array of the start squares of the board.
     * @class GameWindow
     */
    public WStartSquare[] getStartSquares(){
        WStartSquare[] startSquares = new WStartSquare[2];
        assert controller != null;
        startSquares[0] = new WStartSquare(controller.getPlayers()[0].getColor(), controller.getBoard().getYellowStart());
        startSquares[1] = new WStartSquare(controller.getPlayers()[1].getColor(), controller.getBoard().getRedStart());
        return startSquares;
    }

    /**
     * Accessor method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Initializes an array of the home squares of the board.
     * @class GameWindow
     */
    public WHomeSquare[] getHomeSquares(){
        WHomeSquare[] homeSquares = new WHomeSquare[2];
        assert controller != null;
        homeSquares[0] = new WHomeSquare(controller.getPlayers()[0].getColor(), controller.getBoard().getYellowHomeSquare());
        homeSquares[1] = new WHomeSquare(controller.getPlayers()[1].getColor(), controller.getBoard().getRedHomeSquare());
        return homeSquares;
    }

    /**
     * Accessor method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Initializes an array of the safetyZone squares of the board.
     * @class GameWindow
     */
    public WSafetyZoneSquare[] getSafetyZone(){
        SafetyZoneSquare[] YellowzoneSquares = controller.getBoard().getYellowSafetyZoneSquares();
        SafetyZoneSquare[] RedzoneSquares = controller.getBoard().getRedSafetyZoneSquares();
        WSafetyZoneSquare[] safeties = new WSafetyZoneSquare[10];
        for (int i = 0; i < 10; i++){
            if(i < 5)
                safeties[i] = new WSafetyZoneSquare(controller.getPlayers()[0].getColor(), YellowzoneSquares[i]);
            else
                safeties[i] = new WSafetyZoneSquare(controller.getPlayers()[1].getColor(), RedzoneSquares[i - 5]);
        }
        return safeties;
    }

    /**
     * Accessor method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Initializes an array of the pawns of the board.
     * @class GameWindow
     */
    public WPawn[] getPawns() {
        WPawn[] pawns = new WPawn[4];
        assert controller != null;
        pawns[0] = new WPawn(controller.getPlayers()[0].getPawn(0), cldr);
        pawns[1] = new WPawn(controller.getPlayers()[0].getPawn(1), cldr);
        pawns[2] = new WPawn(controller.getPlayers()[1].getPawn(0), cldr);
        pawns[3] = new WPawn(controller.getPlayers()[1].getPawn(1), cldr);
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
