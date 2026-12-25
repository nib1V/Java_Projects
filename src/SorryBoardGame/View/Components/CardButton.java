package SorryBoardGame.View.Components;

import SorryBoardGame.Controller.controller;
import SorryBoardGame.Model.Cards.Card;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class CardButton extends JButton{
    private final controller controller;
    private final ClassLoader cldr;
    /**
     * Constructor of {@code CardButton} Class.<br>
     * <b>Post-Condition:</b> Creates a button with the image of the front of the drawn card.
     * @class CardButton
     */
    public CardButton(controller controller, ClassLoader cldr){
        super();
        this.controller = controller;
        this.cldr = cldr;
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
        URL imageURL = cldr.getResource(card.getCard());
        assert imageURL != null;
        Image image = new ImageIcon(imageURL).getImage();
        image = image.getScaledInstance(120, 190, java.awt.Image.SCALE_SMOOTH);
        setIcon(new ImageIcon(image));
        setVisible(true);
        addActionListener(e -> {
            controller.getMoves();
        });
    }
}
