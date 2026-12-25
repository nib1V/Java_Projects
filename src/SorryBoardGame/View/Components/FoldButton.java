package SorryBoardGame.View.Components;

import SorryBoardGame.Controller.controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FoldButton extends JButton implements ActionListener {
    private final controller controller;
    /**
     * Constructor of {@code FoldButton} Class.<br>
     * <b>Post-Condition:</b> Creates a Red Fold Button.
     * @class FoldButton
     */
    public FoldButton(controller controller){
        super("Fold Button");
        this.controller = controller;
        setBackground(Color.RED);
        setBounds(30, 390, 250, 50);
        setFont(new Font("Arial Black", Font.BOLD, 14));
        setVisible(true);
    }

    /**
     * Transformer method of {@code FoldButton} Class.<br>
     * <b>Pre-Condition:</b> The Player must have no other move to FOLD.<br>
     * <b>Post-Condition:</b> Pressing the fold button causes the game to change the turn
     * to the other player via the method changeTurn of the controller.
     * @class FoldButton
     * @param e the fold button being pressed
     */
    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
