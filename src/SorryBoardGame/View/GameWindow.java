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
import java.util.ArrayList;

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

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Repaints and Revalidates the front panel to show the newly drawn card.
     * @class GameWindow
     */
    public void updateCard(Card c) {
        cardButton.setCard(c);
        front.revalidate();
        front.repaint();
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Makes the Previously Drawn card disappear.
     * @class GameWindow
     */
    public void disposeCard(){
        cardButton.setVisible(false);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     */
    public void OneMove(){
        JOptionPane.showMessageDialog(null, "You can only move 1 backward",
                "Information Window", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     */
    public void TenMove(){
        JOptionPane.showMessageDialog(null, "You can only move 10 forward",
                "Information Window", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     */
    public void drawAgain(){
        JOptionPane.showMessageDialog(null, "You can draw again\n");
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     */
    public void drawAgain2(){
        JOptionPane.showMessageDialog(null, "You have no legal moves so you must draw again\n");
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     */
    public void sevenPawn1Popup(){
        JOptionPane.showMessageDialog(null, "You can only move Pawn1 Seven squares forward",
                "Information Window", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     */
    public void sevenPawn2Popup(){
        JOptionPane.showMessageDialog(null, "You can only move Pawn2 Seven squares forward",
                "Information Window", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     */
    public void movePawn1(){
        JOptionPane.showMessageDialog(null, "You can only move Pawn1",
                "Information Window", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     */
    public void movePawn2(){
        JOptionPane.showMessageDialog(null, "You can only move Pawn2",
                "Information Window", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     */
    public void foldWindow(){
        JOptionPane.showMessageDialog(null, "You have no legal moves and therefore\n" +
                "you have to press the FOLD button!");
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     */
    public void opPawn1Popup(){
        JOptionPane.showMessageDialog(null, "You can only move to opposition's Pawn1",
                "Information Window", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     */
    public void opPawn2Popup(){
        JOptionPane.showMessageDialog(null, "You can only move to opposition's Pawn2",
                "Information Window", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     */
    public void ElevenMove(){
        JOptionPane.showMessageDialog(null, "You can only move 11 forward",
                "Information Window", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to inform the user accordingly
     * @class GameWindow
     * @param name the name of the winning player
     */
    public void winnerMessagePopup(String name){
        JOptionPane.showMessageDialog(null, "Congratulations you won: " + name);
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to ask the user on what move to make after drawing NumberSevenCard.
     * Also, it returns the users choice.
     * @class GameWindow
     */
    public int SevenMove(int selection, boolean[] choices){
        ArrayList<String> select = new ArrayList<>();
        int start, finish;
        if (selection == 0){
            start = 0;
            finish = 4;
        }
        else {
            start = 4;
            finish = 8;
        }
        for (int i = start; i < finish; i++) {
            if (choices[i]) {
                if (i == 4 || i == 0)
                    select.add(" 7 - 0 ");
                else if (i == 5 || i == 1)
                    select.add(" 6 - 1 ");
                else if (i == 6 || i == 2)
                    select.add(" 5 - 2 ");
                else if (i == 7 || i == 3)
                    select.add(" 4 - 3 ");
            }
        }
        Object[] ch = select.toArray();
        int choice = JOptionPane.showOptionDialog(null, "Choose how to split the move",
                "Choice Window", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null , ch, ch[0]);
        if (choice == -1) {
            JOptionPane.showMessageDialog(null, "Wrong Input!", "Error Window"
                    , JOptionPane.ERROR_MESSAGE);
            System.exit(-1);
        }
        return choice;
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to ask the user on what move to make.
     * Also, it returns the choice of the user.
     * @class GameWindow
     */
    public int pawnReplacePopup(){
        Object[] choice = { "Replace an opponent pawn" , "FOLD" };
        int selection = JOptionPane.showOptionDialog(null, "Choose what you want to do",
                "Choice Window", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null ,choice, choice[0]);
        if (selection == -1) {
            JOptionPane.showMessageDialog(null, "Wrong Input!", "Error Window"
                    , JOptionPane.ERROR_MESSAGE);
            System.exit(-1);
        }
        return selection;
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to ask the user on which one of pawns to move.
     * Also, it returns the choice of the user.
     * @class GameWindow
     */
    public int PawnChoice(){
        Object[] choice = { "Pawn1" , "Pawn2" };
        int selection = JOptionPane.showOptionDialog(null, "Choose Pawn",
                "Choice Window", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null ,choice, choice[0]);
        if (selection == -1) {
            JOptionPane.showMessageDialog(null, "Wrong Input!", "Error Window"
                    , JOptionPane.ERROR_MESSAGE);
            System.exit(-1);
        }
        return selection;
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to ask the user on which one of the opponent's pawns to
     * move to. Also, it returns the choice of the user.
     * @class GameWindow
     */
    public int chooseOpPawn(){
        Object[] choice = { "Pawn1" , "Pawn2" };
        int selection = JOptionPane.showOptionDialog(null, "Choose an Opposition Pawn",
                "Choice Window", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null ,choice, choice[0]);
        if (selection == -1) {
            JOptionPane.showMessageDialog(null, "Wrong Input!", "Error Window"
                    , JOptionPane.ERROR_MESSAGE);
            System.exit(-1);
        }
        return selection;
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to ask the user on what move to make after
     * drawing NumberTenCard or NumberEightCard. Also returns the choice of the user.
     * @class GameWindow
     */
    public int drawOrMoveChoice(){
        Object[] choice1 = { "Move Pawn" , "Draw Again" };
        int selection = JOptionPane.showOptionDialog(null, "Choose What you want to do:",
                "Choice Window", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null ,choice1, choice1[0]);
        if (selection == -1) {
            JOptionPane.showMessageDialog(null, "Wrong Input!", "Error Window"
                    , JOptionPane.ERROR_MESSAGE);
            System.exit(-1);
        }
        return selection;
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to ask the user on what move to make after drawing NumberTenCard.
     * Also returns the choice of the user.
     * @class GameWindow
     */
    public int TenChoice(){
        Object[] choices = { "Move 10 forward" , "Move 1 backward" };
        int choice = JOptionPane.showOptionDialog(null, "Choose a Pawn",
                "Choice Window", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null ,choices, choices[0]);
        if (choice == -1) {
            JOptionPane.showMessageDialog(null, "Wrong Input!", "Error Window"
                    , JOptionPane.ERROR_MESSAGE);
            System.exit(-1);
        }
        return choice;
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays a popup to ask the user on what move to make after drawing NumberElevenCard.
     * Also returns the choice of the user.
     * @class GameWindow
     */
    public int ElevenChoice(){
        Object[] choices = { "Move 11 forward" , "Replace an opponent Pawn" };
        int choice = JOptionPane.showOptionDialog(null, "Choose Move",
                "Choice Window", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null ,choices, choices[0]);
        if (choice == -1) {
            JOptionPane.showMessageDialog(null, "Wrong Input!", "Error Window"
                    , JOptionPane.ERROR_MESSAGE);
            System.exit(-1);
        }
        return choice;
    }

    /**
     * Transformer method of {@code GameWindow} Class.<br>
     * <b>Post-Condition:</b> Displays two popups to get the names of the two users, and then returns them.
     * @class GameWindow
     */
    public static String[] nameInputPopup(){
        String name1 = JOptionPane.showInputDialog(null, "Enter the name of the 1st Player:");
        String name2 = JOptionPane.showInputDialog(null, "Enter the name of the 2nd Player:");
        return new String[]{name1, name2};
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
