package SorryBoardGame.Controller;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Cards.*;
import SorryBoardGame.Model.Deck;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;
import SorryBoardGame.Model.Square.*;
import SorryBoardGame.View.GameWindow;
import javax.swing.*;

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
        String[] names = GameWindow.nameInputPopup();
        myBoard = new Board(names[0], names[1]);
        players = myBoard.getPlayers();
        gameGUI = new GameWindow(this);
    }

    /**
     * Accessor method of {@code controller} Class.<br>
     * <b>Post-Condition:</b> Returns the name of the winning player
     * @class controller
     */
    public String getWinner() {return winner;}

    /**
     * Transformer method of {@code controller} Class.<br>
     * <b>Pre-Condition:</b> Must be called only after the home squares of a player are full.<br>
     * <b>Post-Condition:</b> Sets the name of the player who won.
     * @class controller
     */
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
        gameGUI.winnerMessagePopup(name);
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
                else if(!getPlayer().getPawn(0).getStatus() && !(getPlayer().getPawn(0).getCurrSquare() instanceof HomeSquare))
                    flag1 = CheckStart(false);      //If the Card is a NumberOne or Two Card on start

                if (getPlayer().getPawn(1).getStatus()){
                    flag2 = CheckCards(false, 1);
                }
                else if(!getPlayer().getPawn(1).getStatus() && !(getPlayer().getPawn(1).getCurrSquare() instanceof HomeSquare))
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
                    if (!((square instanceof SafetyZoneSquare) || (square instanceof HomeSquare) ||     //Here it cant be active and in a homeSquare
                            square instanceof StartSquare)){
                        op1 = true;
                    }
                }
                if (opposition.getPawn(1).getStatus()) {
                    Square square = opposition.getPawn(1).getCurrSquare();
                    if (!((square instanceof SafetyZoneSquare) || (square instanceof HomeSquare) ||     //Here it cant be active and in a homeSquare
                            square instanceof StartSquare)){
                        op2 = true;
                    }
                }
            } else {
                Player opposition = getPlayers()[0];
                if (opposition.getPawn(0).getStatus()){
                    Square square = opposition.getPawn(0).getCurrSquare();
                    if (!((square instanceof SafetyZoneSquare) || (square instanceof HomeSquare) ||      //Here it cant be active and in a homeSquare
                            square instanceof StartSquare)){
                        op1 = true;
                    }
                }
                if (opposition.getPawn(1).getStatus()) {
                    Square square = opposition.getPawn(1).getCurrSquare();
                    if (!((square instanceof SafetyZoneSquare) || (square instanceof HomeSquare) ||     //Here it cant be active and in a homeSquare
                            square instanceof StartSquare)){
                        op2 = true;
                    }
                }
            }
            if ((op1 || op2) && getCurrentCard() instanceof SorryCard){
                if ((!getPlayer().getPawn(0).getStatus() && !(getPlayer().getPawn(0).getCurrSquare() instanceof HomeSquare))
                        && (!getPlayer().getPawn(1).getStatus() && !(getPlayer().getPawn(1).getCurrSquare() instanceof HomeSquare))){
                    flag1 = true;
                    flag2 = true;
                } else if (!getPlayer().getPawn(0).getStatus() && !(getPlayer().getPawn(0).getCurrSquare() instanceof HomeSquare)) {
                    flag1 = true;
                }
                else if (!getPlayer().getPawn(1).getStatus() && !(getPlayer().getPawn(1).getCurrSquare() instanceof HomeSquare)){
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
            gameGUI.drawAgain();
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
                gameGUI.foldWindow();
                setHasPlayerFold(true);
            }
            if (!hasPlayerFold()){
                ChangeTurn();
                setCardTaken(false);
            }
        }
        else if (flag1 && flag2){
            if (selection1 == 0 || selection1 == 2){
                int selection = gameGUI.PawnChoice();
                SwapCardChoice(op1, op2);
                makeMove(getPlayer().getPawn(selection));
            }
        }
        else if (flag1) {
            if (selection1 == 0 || selection1 == 2){
                gameGUI.movePawn1();
                SwapCardChoice(op1, op2);
                makeMove(getPlayer().getPawn(0));
            }

        }
        else if (flag2) {
            if (selection1 == 0 || selection1 == 2){
                gameGUI.movePawn2();
                SwapCardChoice(op1, op2);
                makeMove(getPlayer().getPawn(1));
            }
        }
        else {
            if (getCurrentCard() instanceof NumberTwoCard) {
                gameGUI.drawAgain2();
                setHasPlayerFold(false);
                setCardTaken(false);
            }
            else{
                gameGUI.foldWindow();
                setHasPlayerFold(true);
            }
        }

        //=================================================
        gameGUI.disposeCard();
        setHasPlayedCard(true);
        updateWindow();
    }

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Pre-Condition:</b> Must have already run some calculations correctly to acquire the choices.<br>
     * <b>Post-Condition:</b> Calls some windows from gameGUI and makes moves according to the user's
     * choice or their possible moves.
     * @class controller
     */
    private void SevenCardChoice(boolean[] choices){
        if ((choices[0] || choices[1] || choices[2] || choices[3]) && (choices[4] || choices[5] || choices[6] || choices[7])) {       //Both pawns are going to be able to move
            int selection = gameGUI.PawnChoice();
            int choice = gameGUI.SevenMove(selection, choices);
            ((NumberSevenCard)getCurrentCard()).setChoice(choice);
            getCurrentCard().movePawn(getPlayer().getPawn(selection), getBoard());
        }
        else if (choices[0] || choices[1] || choices[2] || choices[3]) {
            gameGUI.sevenPawn1Popup();
            ((NumberSevenCard)currCard).setChoice(0);
            getCurrentCard().movePawn(getPlayer().getPawn(0), getBoard());
        }
        else if (choices[4] || choices[5] || choices[6] || choices[7]) {
            gameGUI.sevenPawn2Popup();
            ((NumberSevenCard)currCard).setChoice(0);
            getCurrentCard().movePawn(getPlayer().getPawn(1), getBoard());
        }
        else {
            gameGUI.foldWindow();
            setHasPlayerFold(true);
        }
        if (!hasPlayerFold()){
            ChangeTurn();
            setCardTaken(false);
        }
    }

    /**
     * Observer method of {@code controller} Class.<br>
     * <b>Pre-Condition:</b> Runs Calculations to check if moving the pawns is possible for
     * every combination that card(=7) allows.<br>
     * <b>Post-Condition:</b> Returns a boolean value that corresponds if the player can
     * move from the start or not.
     */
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

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Pre-Condition:</b> Must have already run some calculations correctly to acquire the flags.<br>
     * <b>Post-Condition:</b> Calls some windows from gameGUI and makes moves accordingly
     * @class controller
     */
    private void ElevenCardChoice(boolean flag1, boolean flag2, boolean flag3, boolean flag4, boolean op1, boolean op2){
        if ((flag1 || flag3) && (flag2 || flag4)){
            int selection = gameGUI.PawnChoice();
            if (selection == 0){
                ElevenMoveChoice(flag1, flag3, op1, op2);
                if (!hasPlayerFold())
                    getCurrentCard().movePawn(getPlayer().getPawn(0), getBoard());
            }
            else if (selection == 1){
                ElevenMoveChoice(flag2, flag4, op1, op2);
                if (!hasPlayerFold())
                    getCurrentCard().movePawn(getPlayer().getPawn(1), getBoard());
            }
        }
        else if (flag1 || flag3){
            gameGUI.movePawn1();
            ElevenMoveChoice(flag1, flag3, op1, op2);
            if (!hasPlayerFold())
                getCurrentCard().movePawn(getPlayer().getPawn(0), getBoard());
        }
        else if (flag2 || flag4) {
            gameGUI.movePawn2();
            ElevenMoveChoice(flag2, flag4, op1, op2);
            if (!hasPlayerFold())
                getCurrentCard().movePawn(getPlayer().getPawn(1), getBoard());
        }
        else {
            gameGUI.foldWindow();
            setHasPlayerFold(true);
        }
        if (!hasPlayerFold()){
            ChangeTurn();
            setCardTaken(false);
        }
    }

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Pre-Condition:</b> Must have already run some calculations correctly to acquire the flags.<br>
     * <b>Post-Condition:</b> Calls some windows from gameGUI and sets the card's choice
     * attribute according to the user's choice
     * or available moves.
     * @class controller
     */
    private void ElevenMoveChoice(boolean flag1, boolean flag2, boolean op1, boolean op2) {
        if (flag1 && flag2){
            int choice = gameGUI.ElevenChoice();
            if (choice == 1)
                SwapCardChoice(op1, op2);
            ((NumberElevenCard)currCard).setChoice(choice);
        }
        else if (flag2){                //Flag3 or flag4 goes here about the 11 forward move
            gameGUI.ElevenMove();
            ((NumberElevenCard)currCard).setChoice(0);
        }
        else if (flag1) {
            int choice  = gameGUI.pawnReplacePopup();
            if (choice == 0){
                SwapCardChoice(op1, op2);
                ((NumberElevenCard)currCard).setChoice(1);
            }
            else
                setHasPlayerFold(true);
        }
    }

    /**
     * Accessor method of {@code controller} class.<br>
     * <b>Pre-Condition:</b> Must have already run some calculations correctly to acquire the flags.<br>
     * <b>Post-Condition:</b> Calls a window from gameGUI to get the user's choice to draw or move.
     * @class controller
     */
    private int DrawAgainChoice(boolean flag1, boolean flag2) {
        int selection1 = 2;
        if (getCurrentCard() instanceof NumberEightCard || getCurrentCard() instanceof NumberTwelveCard){
            if (flag1 || flag2){
                selection1 = gameGUI.drawOrMoveChoice();
            }
            else
                selection1 = 1;
        }
        return selection1;
    }

    /**
     * Observer method of {@code controller} Class.<br>
     * <b>Pre-Condition:</b> Runs Calculations to check if moving from the pawn's current square is possible.<br>
     * <b>Post-Condition:</b> Returns a boolean value that corresponds if the player can
     * move that pawn or not
     */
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

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Pre-Condition:</b> Must have already run some calculations correctly to acquire the flags about the oppositions pawns.<br>
     * <b>Post-Condition:</b> Calls some windows from gameGUI and makes moves accordingly.
     * @class controller
     */
    private void SwapCardChoice(boolean op1, boolean op2){
        if (op1 && op2){
            int selection = gameGUI.chooseOpPawn();
            if (getCurrentCard() instanceof SorryCard)
                ((SorryCard)currCard).setChoice(selection);
            else if (getCurrentCard() instanceof NumberElevenCard)
                ((NumberElevenCard)currCard).setPawnChoice(selection);
        }
        else if(op1){
            gameGUI.opPawn1Popup();
            if (getCurrentCard() instanceof SorryCard)
                ((SorryCard)currCard).setChoice(0);
            else if (getCurrentCard() instanceof NumberElevenCard)
                ((NumberElevenCard)currCard).setPawnChoice(0);
        }
        else if(op2) {
            gameGUI.opPawn2Popup();
            if (getCurrentCard() instanceof SorryCard)
                ((SorryCard)currCard).setChoice(1);
            else if (getCurrentCard() instanceof NumberElevenCard)
                ((NumberElevenCard)currCard).setPawnChoice(1);
        }
    }

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Pre-Condition:</b> Must have already run some calculations correctly to acquire the flags.<br>
     * <b>Post-Condition:</b> Calls some windows from gameGUI and makes moves accordingly
     * @class controller
     */
    private void MultiChoiceWindow(boolean flag1, boolean flag2, boolean flag3, boolean flag4){
        if ((flag1 || flag3) && (flag2 || flag4)){
            int selection = gameGUI.PawnChoice();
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
            gameGUI.movePawn1();
            MoveChoice(flag1, flag3);
            getCurrentCard().movePawn(getPlayer().getPawn(0), getBoard());
        }
        else if (flag2 || flag4) {
            gameGUI.movePawn2();
            MoveChoice(flag2, flag4);
            getCurrentCard().movePawn(getPlayer().getPawn(1), getBoard());
        }
        else {
            gameGUI.foldWindow();
            setHasPlayerFold(true);
        }
        if (!hasPlayerFold()){
            ChangeTurn();
            setCardTaken(false);
        }
    }

    /**
     * Transformer method of {@code controller} Class.<br>
     * <b>Pre-Condition:</b> Must have already run some calculations correctly to acquire the flags.<br>
     * <b>Post-Condition:</b> Calls some windows from gameGUI and makes changes the card's choice accordingly.
     * @class controller
     */
    public void MoveChoice(boolean flag1, boolean flag2) {
        if (flag1 && flag2){
            int choice = gameGUI.TenChoice();
            ((NumberTenCard)getCurrentCard()).setChoice(choice);
        }
        else if (flag1) {
            gameGUI.TenMove();
            ((NumberTenCard)getCurrentCard()).setChoice(0);
        }
        else {
            gameGUI.OneMove();
            ((NumberTenCard)getCurrentCard()).setChoice(1);
        }
    }

    /**
     * Observer method of {@code controller} Class.<br>
     * <b>Pre-Condition:</b> Runs Calculations to check if moving from the start is possible when card (1 or 2) is drawn.<br>
     * <b>Post-Condition:</b> Returns a boolean value that corresponds if the player can
     * move from the start or not.
     */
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

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Post-Condition:</b> Updates the status on whether the player can fold
     * @class controller
     */
    public void setHasPlayerFold(boolean hasPlayerFold) {this.hasPlayerFold = hasPlayerFold;}

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Post-Condition:</b> Updates the window using the corresponding method of class {@code GameWindow}.
     * @class controller
     */
    public void updateWindow(){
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
        if (hasGameFinished()) gameEnd(getWinner());
        gameGUI.updateWindow();
    }

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Post-Condition:</b> Updates the content of the textBox accordingly.
     * @class controller
     */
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
     * Player Playing according to the card drawn using {@code movePawn} method.
     * @class controller
     * @param pawn the pawn that was selected
     */
    public void makeMove(Pawn pawn){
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
     * Transformer method of {@code controller} class.<br>
     * <b>Post-Condition:</b> Updates the current card of the board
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

    /**
     * Observer method of {@code controller} Class.<br>
     * <b>Post-Condition:</b> Returns a boolean value that corresponds if the player
     * has taken the drawn card or not
     * @class controller
     */
    public boolean isCardTaken() {return cardTaken;}

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Post-Condition:</b> Updates the status on whether the card that was drawn has been taken.
     * @class controller
     */
    public void setCardTaken(boolean cardTaken) {this.cardTaken = cardTaken;}

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Post-Condition:</b> Updates the card that was drawn and sets up the
     * rest of the GUI accordingly.
     * @class controller
     */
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

    /**
     * Accessor method of {@code controller} Class.
     * <b>Post-Condition:</b> Returns the remaining number of cards.
     * @class controller
     */
    public int getCardsRemaining() {return cardsRemaining;}

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Post-Condition:</b> Updates the number of cards remaining in the deck used by the textBox.
     * @class controller
     */
    public void setCardsRemaining(int cardsRemaining) {
        if (cardsRemaining == -1) this.cardsRemaining = 44;
        else this.cardsRemaining = cardsRemaining;
    }

    /**
     * Observer method of {@code controller} Class.<br>
     * <b>Post-Condition:</b> Returns a boolean value that corresponds if the player
     * has played the drawn card or not.
     * @class controller
     */
    public boolean isHasPlayedCard() {return hasPlayedCard;}

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Post-Condition:</b> Updates the status on whether the card that was drawn ahs been played.
     * @class controller
     */
    public void setHasPlayedCard(boolean hasPlayedCard) {this.hasPlayedCard = hasPlayedCard;}

    /**
     * Transformer method of {@code controller} class.<br>
     * <b>Pre-Condition:</b> One of the players must have both pawns in their homeSquare
     * <b>Post-Condition:</b> Returns whether the game has finished or not
     * @class controller
     */
    public void setHasGameFinished(boolean hasGameFinished) {this.hasGameFinished = hasGameFinished;}

    public static void main(String[] args){
        controller Game = new controller();
    }
}
