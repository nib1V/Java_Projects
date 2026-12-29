package SorryBoardGame.Controller;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Cards.*;
import SorryBoardGame.Model.Deck;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.*;
import SorryBoardGame.View.GameWindow;
import javax.swing.*;
import java.util.ArrayList;

import static SorryBoardGame.Model.Resources.RED;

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
    private boolean hasPlayerFold = false;
    private String winner;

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

    public String getWinner() {return winner;}

    public void setWinner(String winner) {this.winner = winner;}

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
    public boolean hasGameFinished(){return hasGameFinished;}

    /**
     * Transformer method of {@code controller} Class.<br>
     * <b>Pre-Condition:</b> Must be called only after the game has ended.<br>
     * <b>Post-Condition:</b> Terminates the Program.
     * @class controller
     */
    public void gameEnd(String name){
        JOptionPane.showMessageDialog(null, "Congratulations you won: " + name);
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
        if (hasGameFinished()) gameEnd(getWinner());
        if (isHasPlayedCard()) return;
        boolean flag1 = false;               //Boolean value used if no move can be made for the first pawn
        boolean flag2 = false;              //Boolean value used if no move can be made for the second pawn

        boolean flag3 = false;          //flags used to calculate move -1 on pawn1
        boolean flag4 = false;          //flags used to calculate move -1 on pawn2

        boolean[] choices = new boolean[8];     //Used to represent all 8 possible moves of NumberSevenCard
        //If the card is of NumberCard type
        if (getCurrentCard() instanceof NumberCard){
            if (getCurrentCard() instanceof NumberSevenCard){
               if (getPlayer().getPawn(0).getStatus() && getPlayer().getPawn(1).getStatus()){
                   // 7 - 0
                   int oldPosition = getPlayer().getPawn(0).getPosition();
                   choices[0] = getPlayer().getPawn(0).setPosition(7, getBoard());
                   if (choices[0])
                       getPlayer().getPawn(0).setExactPosition(oldPosition);

                   // 0 - 7
                   oldPosition = getPlayer().getPawn(1).getPosition();
                   choices[4] = getPlayer().getPawn(1).setPosition(7, getBoard());
                   if (choices[4])
                       getPlayer().getPawn(1).setExactPosition(oldPosition);

                   // 6 - 1
                   choices[1] = DoubleMove(6, 1);

                    // 1 - 6
                   choices[5] = DoubleMove(1, 6);

                   // 5 - 2
                   choices[2] = DoubleMove(5, 2);

                   // 2 - 5
                   choices[6] = DoubleMove(2, 5);

                   // 4 - 3
                   choices[3] = DoubleMove(4, 3);

                   // 3 -4
                   choices[7] = DoubleMove(3, 4);
               }
               else if (getPlayer().getPawn(0).getStatus()) {
                   int oldPosition = getPlayer().getPawn(0).getPosition();
                   choices[0] = getPlayer().getPawn(0).setPosition(7, getBoard());
                   if (choices[0])
                       getPlayer().getPawn(0).setExactPosition(oldPosition);
               }
               else if (getPlayer().getPawn(1).getStatus()) {
                   int oldPosition = getPlayer().getPawn(1).getPosition();
                   choices[4] = getPlayer().getPawn(1).setPosition(7, getBoard());
                   if (choices[4])
                       getPlayer().getPawn(1).setExactPosition(oldPosition);
               }
            }
            else if (getCurrentCard() instanceof NumberElevenCard){
                if (getPlayer().getPawn(0).getStatus()){
                    //Moving 11 squares forward
                    int oldPosition = getPlayer().getPawn(0).getPosition();
                    flag3 = getPlayer().getPawn(0).setPosition(11, getBoard());
                    if (flag3)
                        getPlayer().getPawn(0).setExactPosition(oldPosition);
                }
                else if (getPlayer().getPawn(1).getStatus()) {
                    //Moving 11 squares forward
                    int oldPosition = getPlayer().getPawn(0).getPosition();
                    flag4 = getPlayer().getPawn(0).setPosition(11, getBoard());
                    if (flag4)
                        getPlayer().getPawn(0).setExactPosition(oldPosition);
                }
            }
            else if (getCurrentCard() instanceof NumberTenCard){
                if (getPlayer().getPawn(0).getStatus()){
                    //Moving the pawn 10 forward
                    int oldPosition = getPlayer().getPawn(0).getPosition();
                    flag1 = getPlayer().getPawn(0).setPosition(10, getBoard());
                    if (flag1)
                        getPlayer().getPawn(0).setExactPosition(oldPosition);

                    //Moving the pawn 1 backward
                    oldPosition = getPlayer().getPawn(0).getPosition();
                    flag3 = getPlayer().getPawn(0).setPosition(-1, getBoard());
                    if (flag3)
                        getPlayer().getPawn(0).setExactPosition(oldPosition);
                }
                if (getPlayer().getPawn(1).getStatus()){
                    //Moving the pawn 10 forward
                    int oldPosition = getPlayer().getPawn(1).getPosition();
                    flag2 = getPlayer().getPawn(1).setPosition(10, getBoard());
                    if (flag2)
                        getPlayer().getPawn(1).setExactPosition(oldPosition);

                    //Moving the pawn 1 backward
                    oldPosition = getPlayer().getPawn(1).getPosition();
                    flag4 = getPlayer().getPawn(1).setPosition(-1, getBoard());
                    if (flag4)
                        getPlayer().getPawn(1).setExactPosition(oldPosition);
                }
            }
            else{
                if (getPlayer().getPawn(0).getStatus()){
                    flag1 = CheckCards(false, 0);
                }
                else
                    flag1 = CheckStart(false);      //If the Card is a NumberOne or Two Card on start

                if (getPlayer().getPawn(1).getStatus()){
                    flag2 = CheckCards(false, 1);
                }
                else
                    flag2 = CheckStart(false);      //If the Card is a NumberOne or Two Card on start
            }
        }

        //If the card is a SorryCard
        boolean op1 = false;
        boolean op2 = false;
        if (getCurrentCard() instanceof SorryCard || getCurrentCard() instanceof NumberElevenCard){
            Player player = getPlayer();
            if (getPlayers()[0] == player){
                Player opposition = getPlayers()[1];
                if (opposition.getPawn(0).getStatus()){
                    Square square = opposition.getPawn(0).getCurrSquare();
                    if (!((square instanceof SafetyZoneSquare) || (square instanceof HomeSquare) ||
                            square instanceof StartSquare)){
                        op1 = true;
                    }
                }
                if (opposition.getPawn(1).getStatus()) {
                    Square square = opposition.getPawn(1).getCurrSquare();
                    if (!((square instanceof SafetyZoneSquare) || (square instanceof HomeSquare) ||
                            square instanceof StartSquare)){
                        op2 = true;
                    }
                }
            } else {
                Player opposition = getPlayers()[0];
                if (opposition.getPawn(0).getStatus()){
                    Square square = opposition.getPawn(0).getCurrSquare();
                    if (!((square instanceof SafetyZoneSquare) || (square instanceof HomeSquare) ||
                            square instanceof StartSquare)){
                        op1 = true;
                    }
                }
                if (opposition.getPawn(1).getStatus()) {
                    Square square = opposition.getPawn(1).getCurrSquare();
                    if (!((square instanceof SafetyZoneSquare) || (square instanceof HomeSquare) ||
                            square instanceof StartSquare)){
                        op2 = true;
                    }
                }
            }
            if ((op1 || op2) && getCurrentCard() instanceof SorryCard){
                if (!getPlayer().getPawn(0).getStatus() && !getPlayer().getPawn(1).getStatus()){
                    flag1 = true;
                    flag2 = true;
                } else if (!getPlayer().getPawn(0).getStatus()) {
                    flag1 = true;
                }
                else if (!getPlayer().getPawn(1).getStatus()){
                    flag2 = true;
                }
                else
                    setHasPlayerFold(true);
            } else if ((op1 || op2) && getCurrentCard() instanceof NumberElevenCard) {
                Pawn p1 = getPlayer().getPawn(0);
                Pawn p2 = getPlayer().getPawn(1);
                if (p1.getStatus() && !(p1.getCurrSquare() instanceof SafetyZoneSquare || p1.getCurrSquare() instanceof StartSquare)
                        && p2.getStatus() && !(p2.getCurrSquare() instanceof SafetyZoneSquare || p2.getCurrSquare() instanceof StartSquare)){
                    flag1 = true;
                    flag2 = true;
                }
                else if (p1.getStatus() && !(p1.getCurrSquare() instanceof SafetyZoneSquare || p1.getCurrSquare() instanceof StartSquare)) {
                    flag1 = true;
                }
                else if (p2.getStatus() && !(p2.getCurrSquare() instanceof SafetyZoneSquare || p2.getCurrSquare() instanceof StartSquare)){
                    flag2 = true;
                }
                else
                    setHasPlayerFold(true);
            } else
                setHasPlayerFold(true);
        }

        int selection1 = DrawAgainChoice(flag1, flag2);
        if (selection1 == 1) {
            JOptionPane.showMessageDialog(null, "You can draw again\n");
            setHasPlayerFold(false);
            setCardTaken(false);
        }
        else if (getCurrentCard() instanceof  NumberSevenCard) {
            SevenCardChoice(choices);
        }
        else if (getCurrentCard() instanceof NumberElevenCard){
            ElevenCardChoice(flag1, flag2, flag3, flag4, op1, op2);
        }
        else if(getCurrentCard() instanceof NumberTenCard){
            MultiChoiceWindow(flag1, flag2, flag3, flag4);
        }
        else if (getCurrentCard() instanceof NumberThreeCard || getCurrentCard() instanceof NumberFiveCard) {
            if (flag1 && flag2){
                getCurrentCard().movePawn(getPlayer().getPawn(0), getBoard());
                getCurrentCard().movePawn(getPlayer().getPawn(1), getBoard());
            }
            else if (flag1) {
                getCurrentCard().movePawn(getPlayer().getPawn(0), getBoard());
            }
            else if (flag2) {
                getCurrentCard().movePawn(getPlayer().getPawn(1), getBoard());
            }
            else {
                JOptionPane.showMessageDialog(null, "You have no legal moves and therefore\n" +
                        "you have to press the FOLD button!");
                setHasPlayerFold(true);
            }
            if (!hasPlayerFold()){
                ChangeTurn();
                setCardTaken(false);
            }
        }
        else if (flag1 && flag2){
            if (selection1 == 0 || selection1 == 2){       //Maybe bug here from selection == -1
                int selection = PawnChoice();
                SwapCardChoice(op1, op2);
                makeMove(getPlayer().getPawn(selection));
            }
        }
        else if (flag1) {
            if (selection1 == 0 || selection1 == 2){
                JOptionPane.showMessageDialog(null, "You can only move Pawn1",
                        "Information Window", JOptionPane.INFORMATION_MESSAGE);
                SwapCardChoice(op1, op2);
                makeMove(getPlayer().getPawn(0));
            }

        }
        else if (flag2) {
            if (selection1 == 0 || selection1 == 2){
                JOptionPane.showMessageDialog(null, "You can only move Pawn1",
                        "Information Window", JOptionPane.INFORMATION_MESSAGE);
                SwapCardChoice(op1, op2);
                makeMove(getPlayer().getPawn(1));
            }
        }
        else {
            if (getCurrentCard() instanceof NumberTwoCard) {
                JOptionPane.showMessageDialog(null, "You have no legal moves so you must draw again\n");
                setHasPlayerFold(false);
                setCardTaken(false);
            }
            else{
                JOptionPane.showMessageDialog(null, "You have no legal moves and therefore\n" +
                        "you have to press the FOLD button!");
                setHasPlayerFold(true);
            }
        }

        //=================================================
        gameGUI.disposeCard();
        setHasPlayedCard(true);
        updateWindow();

        //Check if the game has ended and call gameEnd() if so
        if (getPlayer().getColor() == RED){
            if (getBoard().getRedHomeSquare().hasPawn2()){
                setHasGameFinished(true);
                setWinner(getPlayer().getName());
            }
        }
        else {
            if (getBoard().getYellowHomeSquare().hasPawn2()){
                setHasGameFinished(true);
                setWinner(getPlayer().getName());
            }
        }
    }

    private void SevenCardChoice(boolean[] choices){
        if ((choices[0] || choices[1] || choices[2] || choices[3]) && (choices[4] || choices[5] || choices[6] || choices[7])) {       //Both pawns are going to be able to move
            int selection = PawnChoice();
            SevenMove(selection, choices);
        }
        else if (choices[0] || choices[1] || choices[2] || choices[3]) {
            JOptionPane.showMessageDialog(null, "You can only move Pawn1 Seven squares forward",
                    "Information Window", JOptionPane.INFORMATION_MESSAGE);
            ((NumberSevenCard)currCard).setChoice(0);
            getCurrentCard().movePawn(getPlayer().getPawn(0), getBoard());
        }
        else if (choices[4] || choices[5] || choices[6] || choices[7]) {
            JOptionPane.showMessageDialog(null, "You can only move Pawn2 Seven squares forward",
                    "Information Window", JOptionPane.INFORMATION_MESSAGE);
            ((NumberSevenCard)currCard).setChoice(0);
            getCurrentCard().movePawn(getPlayer().getPawn(1), getBoard());
        }
        else {
            JOptionPane.showMessageDialog(null, "You have no legal moves and therefore\n" +
                    "you have to press the FOLD button!");
            setHasPlayerFold(true);
        }
        if (!hasPlayerFold()){
            ChangeTurn();
            setCardTaken(false);
        }
    }

    private void SevenMove(int selection, boolean[] choices){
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
                if (i == 4)
                    select.add(" 7 - 0 ");
                else if (i == 5)
                    select.add(" 6 - 1 ");
                else if (i == 6)
                    select.add(" 5 - 2 ");
                else if (i == 7)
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
        ((NumberSevenCard)currCard).setChoice(choice);
        getCurrentCard().movePawn(getPlayer().getPawn(selection), getBoard());
    }

    private boolean DoubleMove(int num1, int num2){
        boolean ch;
        int oldPosition = getPlayer().getPawn(0).getPosition();
        ch = getPlayer().getPawn(0).setPosition(num1, getBoard());
        if (ch)
            getPlayer().getPawn(0).setExactPosition(oldPosition);

        oldPosition = getPlayer().getPawn(1).getPosition();
        ch = getPlayer().getPawn(1).setPosition(num2, getBoard());
        if (ch)
            getPlayer().getPawn(1).setExactPosition(oldPosition);

        return ch;
    }

    private void ElevenCardChoice(boolean flag1, boolean flag2, boolean flag3, boolean flag4, boolean op1, boolean op2){
        if ((flag1 || flag3) && (flag2 || flag4)){
            int selection = PawnChoice();
            if (selection == 0){
                ElevenMoveChoice(flag1, flag3, op1, op2);
                getCurrentCard().movePawn(getPlayer().getPawn(0), getBoard());
            }
            else if (selection == 1){
                ElevenMoveChoice(flag2, flag4, op1, op2);
                getCurrentCard().movePawn(getPlayer().getPawn(1), getBoard());
            }
        }
        else if (flag1 || flag3){
            JOptionPane.showMessageDialog(null, "You can only move Pawn1",
                    "Information Window", JOptionPane.INFORMATION_MESSAGE);
            ElevenMoveChoice(flag1, flag3, op1, op2);
            getCurrentCard().movePawn(getPlayer().getPawn(0), getBoard());
        }
        else if (flag2 || flag4) {
            JOptionPane.showMessageDialog(null, "You can only move Pawn2",
                    "Information Window", JOptionPane.INFORMATION_MESSAGE);
            ElevenMoveChoice(flag2, flag4, op1, op2);
            getCurrentCard().movePawn(getPlayer().getPawn(1), getBoard());
        }
        else {
            JOptionPane.showMessageDialog(null, "You have no legal moves and therefore\n" +
                    "you have to press the FOLD button!");
            setHasPlayerFold(true);
        }
        if (!hasPlayerFold()){
            ChangeTurn();
            setCardTaken(false);
        }
    }

    private void ElevenMoveChoice(boolean flag1, boolean flag2, boolean op1, boolean op2) {
        if (flag1 && flag2){
            Object[] choices = { "Move 11 forward" , "Replace an opponent Pawn" };
            int choice = JOptionPane.showOptionDialog(null, "Choose Move",
                    "Choice Window", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                    null ,choices, choices[0]);
            if (choice == -1) {
                JOptionPane.showMessageDialog(null, "Wrong Input!", "Error Window"
                        , JOptionPane.ERROR_MESSAGE);
                System.exit(-1);
            }
            if (choice == 1)
                SwapCardChoice(op1, op2);
            ((NumberElevenCard)currCard).setChoice(choice);
        }
        else if (flag1) {
            JOptionPane.showMessageDialog(null, "You can only move 11 forward",
                    "Information Window", JOptionPane.INFORMATION_MESSAGE);
            ((NumberElevenCard)currCard).setChoice(0);
        }
        else if (flag2){
            JOptionPane.showMessageDialog(null, "You can only replace an opponent's pawn",
                    "Information Window", JOptionPane.INFORMATION_MESSAGE);
            SwapCardChoice(op1, op2);
            ((NumberElevenCard)currCard).setChoice(1);
        }
    }

    private int PawnChoice(){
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

    private int DrawAgainChoice(boolean flag1, boolean flag2) {
        int selection1 = 2;
        if (getCurrentCard() instanceof NumberEightCard || getCurrentCard() instanceof NumberTwelveCard){
            if (flag1 || flag2){
                Object[] choice1 = { "Move Pawn" , "Draw Again" };
                selection1 = JOptionPane.showOptionDialog(null, "Choose What you want to do:",
                        "Choice Window", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                        null ,choice1, choice1[0]);
                if (selection1 == -1) {
                    JOptionPane.showMessageDialog(null, "Wrong Input!", "Error Window"
                            , JOptionPane.ERROR_MESSAGE);
                    System.exit(-1);
                }
            }
            else
                selection1 = 1;
        }
        return selection1;
    }

    private boolean CheckCards(boolean flag1, int i) {
        if (getCurrentCard() instanceof NumberOneCard){
            int oldPosition = getPlayer().getPawn(i).getPosition();
            flag1 = getPlayer().getPawn(i).setPosition(1, getBoard());
            if (flag1)
                getPlayer().getPawn(i).setExactPosition(oldPosition);
        }
        else if (getCurrentCard() instanceof NumberTwoCard) {
            int oldPosition = getPlayer().getPawn(i).getPosition();
            flag1 = getPlayer().getPawn(i).setPosition(2, getBoard());
            if (flag1)
                getPlayer().getPawn(i).setExactPosition(oldPosition);
        }
        else if (getCurrentCard() instanceof NumberThreeCard) {
            int oldPosition = getPlayer().getPawn(i).getPosition();
            flag1 = getPlayer().getPawn(i).setPosition(3, getBoard());
            if (flag1)
                getPlayer().getPawn(i).setExactPosition(oldPosition);
        }
        else if (getCurrentCard() instanceof NumberFourCard) {
            int oldPosition = getPlayer().getPawn(i).getPosition();
            flag1 = getPlayer().getPawn(i).setPosition(-4, getBoard());
            if (flag1)
                getPlayer().getPawn(i).setExactPosition(oldPosition);
        }
        else if (getCurrentCard() instanceof NumberFiveCard) {
            int oldPosition = getPlayer().getPawn(i).getPosition();
            flag1 = getPlayer().getPawn(i).setPosition(5, getBoard());
            if (flag1)
                getPlayer().getPawn(i).setExactPosition(oldPosition);
        }
        else if (getCurrentCard() instanceof NumberEightCard) {
            int oldPosition = getPlayer().getPawn(i).getPosition();
            flag1 = getPlayer().getPawn(i).setPosition(8, getBoard());
            if (flag1)
                getPlayer().getPawn(i).setExactPosition(oldPosition);
        }
        else if (getCurrentCard() instanceof NumberTwelveCard) {
            int oldPosition = getPlayer().getPawn(i).getPosition();
            flag1 = getPlayer().getPawn(i).setPosition(12, getBoard());
            if (flag1)
                getPlayer().getPawn(i).setExactPosition(oldPosition);
        }
        return flag1;
    }

    private void SwapCardChoice(boolean op1, boolean op2){
        if (op1 && op2){
            Object[] choice = { "Pawn1" , "Pawn2" };
            int selection = JOptionPane.showOptionDialog(null, "Choose an Opposition Pawn",
                    "Choice Window", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                    null ,choice, choice[0]);
            if (selection == -1) {
                JOptionPane.showMessageDialog(null, "Wrong Input!", "Error Window"
                        , JOptionPane.ERROR_MESSAGE);
                System.exit(-1);
            }
            if (getCurrentCard() instanceof SorryCard)
                ((SorryCard)currCard).setChoice(selection);
            else if (getCurrentCard() instanceof NumberElevenCard)
                ((NumberElevenCard)currCard).setPawnChoice(selection);
        }
        else if(op1){
            JOptionPane.showMessageDialog(null, "You can only move to opposition's Pawn1",
                    "Information Window", JOptionPane.INFORMATION_MESSAGE);
            if (getCurrentCard() instanceof SorryCard)
                ((SorryCard)currCard).setChoice(0);
            else if (getCurrentCard() instanceof NumberElevenCard)
                ((NumberElevenCard)currCard).setPawnChoice(0);
        }
        else if(op2) {
            JOptionPane.showMessageDialog(null, "You can only move to opposition's Pawn1",
                    "Information Window", JOptionPane.INFORMATION_MESSAGE);
            if (getCurrentCard() instanceof SorryCard)
                ((SorryCard)currCard).setChoice(1);
            else if (getCurrentCard() instanceof NumberElevenCard)
                ((NumberElevenCard)currCard).setPawnChoice(1);
        }
    }

    private void MultiChoiceWindow(boolean flag1, boolean flag2, boolean flag3, boolean flag4){
        if ((flag1 || flag3) && (flag2 || flag4)){
            int selection = PawnChoice();
            if (selection == 0) {    //Chose pawn1
                MoveChoice(flag1, flag3);
                getCurrentCard().movePawn(getPlayer().getPawn(0), getBoard());
            }
            else if (selection == 1) {    //Chose pawn2
                MoveChoice(flag2, flag4);
                getCurrentCard().movePawn(getPlayer().getPawn(1), getBoard());
            }
        }
        else if (flag1 || flag3) {
            JOptionPane.showMessageDialog(null, "You can only move Pawn1",
                    "Information Window", JOptionPane.INFORMATION_MESSAGE);
            MoveChoice(flag1, flag3);
            getCurrentCard().movePawn(getPlayer().getPawn(0), getBoard());
        }
        else if (flag2 || flag4) {
            JOptionPane.showMessageDialog(null, "You can only move Pawn2",
                    "Information Window", JOptionPane.INFORMATION_MESSAGE);
            MoveChoice(flag2, flag4);
            getCurrentCard().movePawn(getPlayer().getPawn(1), getBoard());
        }
        else {
            JOptionPane.showMessageDialog(null, "You have no legal moves and therefore\n" +
                    "you have to press the FOLD button!");
            setHasPlayerFold(true);
        }
        if (!hasPlayerFold()){
            ChangeTurn();
            setCardTaken(false);
        }
    }

    private void MoveChoice(boolean flag1, boolean flag2) {
        if (flag1 && flag2){
            Object[] choices = { "Move 10 forward" , "Move 1 backward" };
            int choice = JOptionPane.showOptionDialog(null, "Choose a Pawn",
                    "Choice Window", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                    null ,choices, choices[0]);
            if (choice == -1) {
                JOptionPane.showMessageDialog(null, "Wrong Input!", "Error Window"
                        , JOptionPane.ERROR_MESSAGE);
                System.exit(-1);
            }
            ((NumberTenCard)currCard).setChoice(choice);
        }
        else if (flag1) {
            JOptionPane.showMessageDialog(null, "You can only move 10 forward",
                    "Information Window", JOptionPane.INFORMATION_MESSAGE);
            ((NumberTenCard)currCard).setChoice(0);
        }
        else {
            JOptionPane.showMessageDialog(null, "You can only move 1 backward",
                    "Information Window", JOptionPane.INFORMATION_MESSAGE);
            ((NumberTenCard)currCard).setChoice(1);
        }
    }

    private boolean CheckStart(boolean flag) {
        if (getCurrentCard() instanceof NumberOneCard || getCurrentCard() instanceof NumberTwoCard){
            if (getBoard().getStart(getPlayer()).hasPawn()){
                EndSlideSquare start;
                if (getPlayer().getColor() == RED)
                    start = (EndSlideSquare) getBoard().getSquares()[0][4];
                else
                    start = (EndSlideSquare) getBoard().getSquares()[15][11];

                if (!start.hasPawn())
                    flag = true;
                else if(start.getPawn().getColor() != getPlayer().getColor())
                    flag = true;
            }
        }
        return flag;
    }

    /**
     * Observer method of {@code controller} Class.<br>
     * <b>Pre-Condition:</b> Must run {@code getMoves} method in order to get all the available moves.<br>
     * <b>Post-Condition:</b> Returns a boolean value that corresponds if the player can
     * fold or not.
     */
    public boolean hasPlayerFold(){return hasPlayerFold;}

    public void setHasPlayerFold(boolean hasPlayerFold) {this.hasPlayerFold = hasPlayerFold;}

    public void updateWindow(){
        gameGUI.updateWindow();
    }

    public void updateTextBox(){
        String turnString = "";
        if (getTurn() == 0) turnString = "Turn: " + getPlayer().getName() + "(Yellow)";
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
     * @param pawn the pawn that was selected
     */
    public void makeMove(Pawn pawn){
        //Handle making the move on the designated pawn the player chose
        //Always check at the end if the game has finished and if so then call gameEnd()
        if (!(getCurrentCard() instanceof NumberTwoCard)) {
            getCurrentCard().movePawn(pawn, getBoard());
            ChangeTurn();
            setCardTaken(false);
        }
        else {
            getCurrentCard().movePawn(pawn, getBoard());
            setCardTaken(false);
        }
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
            setHasPlayerFold(false);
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

    public void setHasGameFinished(boolean hasGameFinished) {this.hasGameFinished = hasGameFinished;}

    public static void main(String[] args){
        controller Game = new controller();
    }
}
