package SorryBoardGame.View.Components;

import SorryBoardGame.Controller.controller;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class TextBox extends JTextArea {
    private final controller controller;
    /**
     * Constructor of {@code TextBox} Class.<br>
     * <b>Post-Condition:</b> Creates a Text Area that displays the current state
     * of the deck and which player is playing (who's turn it is).
     * @class TextBox
     */
    public TextBox(controller controller){
        super();
        this.controller = controller;
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        setBounds(30, 450, 250, 100);
        setText("Info Box");
        setEditable(false);
        setFont(new Font("Arial Black", Font.BOLD, 13));
        addText("Turn: "+ controller.getPlayer().getName() + "(Yellow)", "Cards Left: 44");
        //The rest of the data will be added by the view every time the controller changes the data from the model.
    }

    /**
     * Transformer method of {@code TextBox} Class.<br>
     * <b>Post-Condition:</b> Adds the new info on the text box accordingly.
     * @class TextBox
     * @param turn the player currently playing
     * @param cardsLeft the number of cards left in the deck
     */
    public void addText(String turn, String cardsLeft){
        setText("Info Box\n\n" +
                turn + "\n" +
                cardsLeft);
    }
}
