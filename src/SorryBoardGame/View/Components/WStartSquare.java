package SorryBoardGame.View.Components;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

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
        setVerticalTextPosition(JLabel.TOP);
        setHorizontalTextPosition(JLabel.CENTER);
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
