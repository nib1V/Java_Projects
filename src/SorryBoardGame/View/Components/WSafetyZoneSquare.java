package SorryBoardGame.View.Components;

import SorryBoardGame.Model.Square.SafetyZoneSquare;
import javax.swing.*;

import static SorryBoardGame.Model.Resources.YELLOW;

public class WSafetyZoneSquare extends JLabel {
    private final SafetyZoneSquare square;
    /**
     * Constructor of {@code WSafetyZoneSquare} Class.<br>
     * <b>Pre-Condition:</b> The given color is either YELLOW or RED.
     * <b>Post-Condition:</b> Creates a SafetyZoneSquare with a Black Border
     * and the color of the player.
     * @class WSafetyZoneSquare
     * @param Color the color of the player
     */
    public WSafetyZoneSquare(int Color, SafetyZoneSquare zoneSquare){
        super();
        this.square = zoneSquare;
        setSize(45, 50);
        setOpaque(true);
        if (Color == YELLOW)
            setBackground(java.awt.Color.YELLOW);
        else
            setBackground(java.awt.Color.RED);
        setBorder(BorderFactory.createLineBorder(java.awt.Color.BLACK, 2));
    }

    /**
     * Accessor method of {@code WSafetyZoneSquare} class.<br>
     * <b>Post-Condition:</b> Returns the SafetyZoneSquare that the WSafetyZoneSquare represents.
     * @class WSafetyZoneSquare
     */
    public SafetyZoneSquare getSquare(){return square;}
}
