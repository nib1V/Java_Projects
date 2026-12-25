package SorryBoardGame.View.Components;

import SorryBoardGame.Controller.controller;
import SorryBoardGame.Model.Cards.Card;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CardButton extends JButton implements ActionListener {
    private final controller controller;
    /**
     * Constructor of {@code CardButton} Class.<br>
     * <b>Post-Condition:</b> Creates a button with the image of the front of the drawn card.
     * @class CardButton
     */
    public CardButton(controller controller){
        super();
        this.controller = controller;
        setBounds(170, 170,120, 190);
        setVisible(false);
    }

    /**
     * Transformer method of {@code CardButton} Class.
     * <b>Pre-Condition:</b> the Card given is the top of the deck.<br>
     * <b>Post-Condition:</b> Sets the image of the button and makes the button visible.
     * @class CardButton
     * @param card the card to be displayed
     */
    public void setCard(Card card){
        setIcon(new ImageIcon(card.getCard()));
        setVisible(true);
    }

    /**
     * Transformer method of {@code CardButton} Class.<br>
     * <b>Pre-Condition:</b> The Card must be clicked by the Player.<br>
     * <b>Post-Condition:</b> Pressing the card applies the available move or gives
     * the Player a dialog Popup to choose what they want to do.
     * @class CardButton
     */
    @Override
    public void actionPerformed(ActionEvent e) {}
}
