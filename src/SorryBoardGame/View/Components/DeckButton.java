package SorryBoardGame.View.Components;

import SorryBoardGame.Controller.controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

public class DeckButton extends JButton implements ActionListener {
    private final controller controller;
    private final ClassLoader cldr;

    /**
     * Constructor of {@code DeckButton} Class.<br>
     * <b>Post-Condition:</b> Creates a button with the image of the back of every card.
     * @class DeckButton
     */
    public DeckButton(controller controller, ClassLoader cldr){
        super();
        this.controller = controller;
        this.cldr = cldr;
        URL imageURL = cldr.getResource("SorryBoardGame/Assets/cards/backCard.png");
        assert imageURL != null;
        Image image = new ImageIcon(imageURL).getImage();
        image = image.getScaledInstance(120, 190, java.awt.Image.SCALE_SMOOTH);
        setIcon(new ImageIcon(image));
        setBounds(30, 170,120, 190);
        setVisible(true);
    }

    /**
     * Transformer method of {@code DeckButton} Class.<br>
     * <b>Pre-Condition:</b> The Deck must be clicked by the Player.<br>
     * <b>Post-Condition:</b> Pressing the deck causes to drawTop() from the deck
     * and updates the CardButton to appear and show the correct card face.
     * @class DeckButton
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        //Test only
        controller.updateCard();
    }
}
