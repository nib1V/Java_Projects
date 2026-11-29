package SorryBoardGame.View.Components;

import javax.swing.*;
import javax.swing.border.LineBorder;

import static SorryBoardGame.Model.Resources.RED;

public class WStartSquare extends JLabel {

    /**
     * Constructor of {@code WStartSquare} Class.<br>
     * <b>Pre-Condition:</b> The Color parameter is only Yellow or Red.<br>
     * <b>Post-Condition:</b> Creates a Start Square.
     * @class WStartSquare
     * @param Color the color of the Square
     */
    public WStartSquare(int Color){
        super("Start");
        if (Color == RED)
            setBorder(new LineBorder(java.awt.Color.RED, 2));
        else
            setBorder(new LineBorder(java.awt.Color.YELLOW, 2));
    }
}
