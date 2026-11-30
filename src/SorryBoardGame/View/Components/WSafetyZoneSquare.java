package SorryBoardGame.View.Components;

import javax.swing.*;
import javax.swing.border.LineBorder;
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
        if (Color == YELLOW)
            setBackground(java.awt.Color.YELLOW);
        else
            setBackground(java.awt.Color.RED);
        setBorder(new LineBorder(java.awt.Color.BLACK));
    }
}
