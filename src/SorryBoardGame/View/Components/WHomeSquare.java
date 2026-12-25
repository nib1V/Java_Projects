package SorryBoardGame.View.Components;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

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
        setVerticalTextPosition(0);
        setHorizontalTextPosition(10);
        setFont(new Font("Arial Black", Font.BOLD, 16));
        setSize(95, 85);
        setOpaque(true);
        setBackground(java.awt.Color.WHITE);
        if (Color == RED)
            setBorder(BorderFactory.createLineBorder(java.awt.Color.RED, 5));
        else
            setBorder(BorderFactory.createLineBorder(java.awt.Color.YELLOW, 5));
    }
}
