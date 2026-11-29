package SorryBoardGame.View.Components;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FoldButton extends JButton implements ActionListener {

    /**
     * Constructor of {@code FoldButton} Class.<br>
     * <b>Post-Condition:</b> Returns a Red Fold Button.
     * @class FoldButton
     */
    public FoldButton(){
        super("Fold Button");
        setBackground(Color.RED);
    }

    /**
     * Transformer method of {@code FoldButton} Class.<br>
     * <b>Pre-Condition:</b> The Player must have no other move to FOLD.<br>
     * <b>Post-Condition:</b> Pressing the fold button causes the game to change the turn
     * to the other player.
     * @class FoldButton
     * @param e the fold button being pressed
     */
    @Override
    public void actionPerformed(ActionEvent e) {}
}
