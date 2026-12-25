package SorryBoardGame.View;

import SorryBoardGame.Controller.controller;
import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Cards.Card;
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
    private final PlayBoard playBoard;
    private final JLayeredPane layeredPane;
    private final ClassLoader cldr;
    private final WPawn[] pawns;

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
                                       getHomeSquares(), getSafetyZone(), pawns);
        this.cardButton = new CardButton(controller);
        this.deckButton = new DeckButton(controller);
        this.foldButton = new FoldButton(controller);
        this.layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(1024, 768));

        //Setting the background
        JPanel back = new JPanel();
        URL imageURL = cldr.getResource("SorryBoardGame/Assets/background.png");
        assert imageURL != null;
        Image image = new ImageIcon(imageURL).getImage();
        JLabel label = new JLabel(new ImageIcon(imageURL));
        back.add(label);
        back.setBounds(0, 0, 1024, 768);

        //Setting the GUI of the window
        JPanel front = new JPanel(null);
        front.setOpaque(false);
        front.setBounds(700, 0, 300, 768);

        layeredPane.add(back, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(front, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(playBoard, JLayeredPane.PALETTE_LAYER);

        JLabel text1 = new JLabel("Receive Card");
        JLabel text2 = new JLabel("Current Card");
        text1.setOpaque(false);
        text2.setOpaque(false);
        text1.setBounds(30, 370, 120, 10);
        text2.setBounds(170, 370, 120, 10);

        front.add(text1);
        front.add(text2);
        front.add(deckButton);
        front.add(cardButton);
        front.add(foldButton);
        front.add(textBox);

        URL logoImageURL = cldr.getResource("SorryBoardGame/Assets/sorryImage.png");
        assert logoImageURL != null;
        Image logoImage = new ImageIcon(logoImageURL).getImage();
        JLabel logo = new JLabel(new ImageIcon(logoImage));
        logo.setBackground(Color.CYAN);
        logo.setBounds(0, 5, 700, 740);
        layeredPane.add(logo, JLayeredPane.PALETTE_LAYER);

        setTitle("Sorry Game!");
        setIconImage(new ImageIcon("SorryBoardGame/Assets/sorryImage.png").getImage());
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
        URL imageURL = cldr.getResource(c.getCard()); //image
        assert imageURL != null;
        Image image = new ImageIcon(imageURL).getImage();
        image = image.getScaledInstance(120, 190, java.awt.Image.SCALE_SMOOTH);
        cardButton.setIcon(new ImageIcon(image));
        layeredPane.repaint();
    }

//    public void updatePawn(int position) {
//        pawn.setBounds(5, 5,50, 60);
//        positions[position].add(pawn, 0);
//        basic_panel.repaint();
//    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Repaints and Revalidates the window after
     * removing and adding the essential components from the change.
     */
    public void updateWindow(){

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
    public void updateButtons(DeckButton deckButton, CardButton cardButton, FoldButton foldButton) {
        URL imageURL = cldr.getResource("SorryBoardGame/Assets/cards/backCard.png");
        assert imageURL != null;
        Image image = new ImageIcon(imageURL).getImage();
        image = image.getScaledInstance(120, 190, java.awt.Image.SCALE_SMOOTH);
        deckButton.setIcon(new ImageIcon(image));
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Pre-Condition:</b> The given textBox is correct.<br>
     * <b>Post-Condition:</b> Adds the textBox to the correct spot on the window.
     * @class GameWindow
     * @param textBox the textBox of the game
     */
    public void updateText(TextBox textBox) {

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
                sq[i][j] = new WSquare(squares[i][j]);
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
        startSquares[0] = new WStartSquare(controller.getPlayers()[0].getColor());
        startSquares[1] = new WStartSquare(controller.getPlayers()[1].getColor());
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
        homeSquares[0] = new WHomeSquare(controller.getPlayers()[0].getColor());
        homeSquares[1] = new WHomeSquare(controller.getPlayers()[1].getColor());
        return homeSquares;
    }

    /**
     * Accessor method of {@code GameWindow} Class.<br>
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
     * Accessor method of {@code GameWindow} Class.<br>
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
