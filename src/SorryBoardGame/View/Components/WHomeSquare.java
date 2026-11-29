package SorryBoardGame.View.Components;

import javax.swing.*;
import javax.swing.border.LineBorder;

import static SorryBoardGame.Model.Resources.RED;

public class WHomeSquare extends JLabel {

    /**
     * Constructor of {@code WHomeSquare} Class.<br>
     * <b>Pre-Condition:</b> The Color parameter is only Yellow or Red.<br>
     * <b>Post-Condition:</b> Creates a Home Square
     * @class WHomeSquare
     * @param Color the color of the Square
     */
    public WHomeSquare(int Color){
        super("Home");
        if (Color == RED)
            setBorder(new LineBorder(java.awt.Color.RED, 2));
        else
            setBorder(new LineBorder(java.awt.Color.YELLOW, 2));
    }
}
