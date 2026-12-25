package SorryBoardGame.View.Components;

import SorryBoardGame.Controller.controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DeckButton extends JButton implements ActionListener {
    private final controller controller;
    /**
     * Constructor of {@code DeckButton} Class.<br>
     * <b>Post-Condition:</b> Creates a button with the image of the back of every card.
     * @class DeckButton
     */
    public DeckButton(controller controller){
        super();
        this.controller = controller;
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
    public void actionPerformed(ActionEvent e) {}
}
