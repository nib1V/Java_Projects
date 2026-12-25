package SorryBoardGame.View.Components;

import SorryBoardGame.Controller.controller;

import javax.swing.*;
import java.awt.*;

public class FoldButton extends JButton{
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
        addActionListener(e -> {
            if (controller.hasPlayerFold()){
                controller.ChangeTurn();
                controller.setHasPlayedCard(false);
                controller.setCardTaken(false);
                controller.updateTextBox();
                controller.updateWindow();
            }
        });
    }
}
