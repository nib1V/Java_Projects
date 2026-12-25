package SorryBoardGame.Controller;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Cards.Card;
import SorryBoardGame.Model.Deck;
import SorryBoardGame.Model.Player;
import SorryBoardGame.View.GameWindow;
import javax.swing.*;

public class controller {
    private int turn = 0;
    private final Board myBoard;
    private final Deck myDeck;
    private final Player[] players;
    private final GameWindow gameGUI;
    private Card currCard;
    private boolean cardTaken = false;
    private int cardsRemaining = 44;
    private boolean hasPlayedCard = false;
    private boolean hasGameFinished = false;
    /**
     * Constructor of class {@code controller}.<br>
     * <b>Post-Condition:</b> Creates and initializes the game
     * @class controller
     */
    public controller(){
        myDeck = new Deck();
        String name1 = JOptionPane.showInputDialog(null, "Enter the name of the 1st Player:");
        String name2 = JOptionPane.showInputDialog(null, "Enter the name of the 2nd Player:");
        myBoard = new Board(name1, name2);
        players = myBoard.getPlayers();
        gameGUI = new GameWindow(this);
    }

    /**
     * Accessor method of {@code controller} Class.<br>
     * <b>Post-Condition:</b> Returns the array of the two players
     * @class controller
     */
    public Player[] getPlayers() {return players;}

    /**
     * Observer method of class {@code controller}.<br>
     * <b>Post-Condition:</b> Returns a boolean value depending on the state of the game.
     * @class controller
     */
//    public boolean hasGameFinished(){}

    /**
     * Transformer method of {@code controller} Class.<br>
     * <b>Pre-Condition:</b> Must be called only after the game has ended.<br>
     * <b>Post-Condition:</b> Terminates the Program.
     * @class controller
     */
    public void gameEnd(){
        String s;
        if (turn == 1) s = "Player1";
        else s = "Player2";
        JOptionPane.showMessageDialog(null, "Congratulations you won: " + s);
        System.exit(0);
    }

    /**
     * Accessor method of {@code controller} class.<br>
     * <b>Post-Condition:</b> Returns the Current Player based on the turn.
     * @class controller
     */
    public Player getPlayer(){
        if (turn == 1)
            return players[1];
        return players[0];
    }

    /**
     * Accessor method of {@code controller} Class.<br>
     * <b>Pre-Condition:</b> A card must have been drawn by the Player using the
     * {@code getCard} method and updating the GUI of the top of the deck.<br>
     * <b>Post-Condition:</b> Updates the GUI Appropriately in order to
     * let the user know what his legal moves are based on the Card he drew.
     * @class controller
     */
    public void getMoves(){
        //Have if-statements according to the type of square the pawn is on and then if it doesn't matter calculate the possible moves for each pawn of the player
        //Then show a dialog message that tells him what pawns he can move or if none then tells him to press the fold button
        //After getting the specific pawn then call makeMove to do that and there check if the square you land on is a slideStart if so move along the slide
        //Handle making moves and moving inside the safety zone squares and to the home squares

        //Test for the Dialog Box
        Object[] options = { "Pawn1", "Pawn2" };
        int selectedValue = JOptionPane.showOptionDialog(null, "Choose The Pawn you want to apply this move on", "Choice Window",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);
        if (selectedValue == 0) System.out.println("Pawn1");
        else if (selectedValue == 1) System.out.println("Pawn2");

        //Still have to add functionality to the getMoves function and makeMove function
        //=================================================
        gameGUI.disposeCard();
        setHasPlayedCard(true);
        updateWindow();
    }

    /**
     * Observer method of {@code controller} Class.<br>
     * <b>Pre-Condition:</b> Must run {@code getMoves} method in order to get all the available moves.<br>
     * <b>Post-Condition:</b> Returns a boolean value that corresponds if the player can
     * fold or not.
     */
    public boolean hasPlayerFold(){
        //Make it so you can't press fold unless you have no moves, or you have a card that can make you do that if there is such
        return isHasPlayedCard();
        //Maybe some more cases here
    }

    public void updateWindow(){
        gameGUI.updateWindow();
    }

    public void updateTextBox(){
        String turnString = "";
        if (turn == 0) turnString = "Turn: " + getPlayer().getName() + "(Yellow)";
        else turnString = "Turn: " + getPlayer().getName() + "(Red)";
        gameGUI.updateText(turnString, "Cards Left: " + getCardsRemaining());
    }

    /**
     * Transformer method of {@code controller} Class.<br>
     * <b>Pre-Condition:</b> The Player must first get the available moves and then make a
     * choice and according to that.<br>
     * <b>Post-Condition:</b> Changes the GUI along with the position of the Pawn(s) of the
     * Player Playing according to the card drawn using {@code setCard} method.
     * @class controller
     */
    public void makeMove(){
        //Handle making the move on the designated pawn the player chose
        //Always check at the end if the game has finished and if so then call gameEnd()
    }

    /**
     * Accessor method of {@code controller} class.<br>
     * <b>Post-Condition:</b> Returns the Top Card of the Deck.
     * @class controller
     */
    public void setCard(){
        currCard = myDeck.drawTop();
    }

    /**
     * Accessor method of {@code controller} class.<br>
     * <b>Post-Condition:</b> Returns the Board of the Game.
     * @class controller
     */
    public Board getBoard(){return myBoard;}

    /**
     * Accessor method of {@code controller} Class.<br>
     * <b>Pre-Condition:</b> The currCard field must have been initialized by
     * drawing a card from the top of the deck using setCard.<br>
     * <b>Post-Condition:</b> Returns the current Drawn Card.
     * @class controller
     */
    public Card getCurrentCard(){return currCard;}

    /**
     * Accessor method of {@code controller} Class.
     * <b>Post-Condition:</b> Returns the turn.
     * @class controller
     */
    public int getTurn() {return turn;}

    /**
     * Transformer method of class {@code controller}.<br>
     * <b>Post-Condition:</b> Changes the turn of the player
     * when {@code Fold} gets pressed or when a player has no more moves to do.
     * @class controller
     */
    public void ChangeTurn(){
        if (turn == 0) turn = 1;
        else turn = 0;
    }

    public boolean isCardTaken() {return cardTaken;}

    public void setCardTaken(boolean cardTaken) {this.cardTaken = cardTaken;}

    public void updateCard(){
        if (!isCardTaken()){
            setCard();
            gameGUI.updateCard(currCard);
            setCardTaken(true);
            setCardsRemaining(cardsRemaining - 1);
            setHasPlayedCard(false);
            updateTextBox();
        }
    }

    public int getCardsRemaining() {return cardsRemaining;}

    public void setCardsRemaining(int cardsRemaining) {
        if (cardsRemaining == -1) this.cardsRemaining = 44;
        else this.cardsRemaining = cardsRemaining;
    }

    public boolean isHasPlayedCard() {return hasPlayedCard;}

    public void setHasPlayedCard(boolean hasPlayedCard) {this.hasPlayedCard = hasPlayedCard;}

    public boolean isHasGameFinished() {return hasGameFinished;}

    public void setHasGameFinished(boolean hasGameFinished) {this.hasGameFinished = hasGameFinished;}

    public static void main(String[] args){
        controller Game = new controller();
    }
}
