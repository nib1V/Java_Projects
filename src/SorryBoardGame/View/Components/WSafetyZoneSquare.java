package SorryBoardGame.View.Components;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

import static SorryBoardGame.Model.Resources.YELLOW;

public class WSafetyZoneSquare extends JLabel {

    /**
     * Constructor of {@code WSafetyZoneSquare} Class.<br>
     * <b>Pre-Condition:</b> The given color is either YELLOW or RED.
     * <b>Post-Condition:</b> Creates a SafetyZoneSquare with a Black Border
     * and the color of the player.
     * @class WSafetyZoneSquare
     * @param Color the color of the player
     */
    public WSafetyZoneSquare(int Color){
        super();
        setSize(45, 50);
        setOpaque(true);
        if (Color == YELLOW)
            setBackground(java.awt.Color.YELLOW);
        else
            setBackground(java.awt.Color.RED);
        setBorder(BorderFactory.createLineBorder(java.awt.Color.BLACK, 2));
    }
}
