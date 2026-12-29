package SorryBoardGame.View.Components;

import SorryBoardGame.Model.Square.StartSquare;
import javax.swing.*;
import java.awt.*;
import static SorryBoardGame.Model.Resources.RED;
import static SorryBoardGame.Model.Resources.YELLOW;

public class WStartSquare extends JLabel {
    private final StartSquare square;
    /**
     * Constructor of {@code WStartSquare} Class.<br>
     * <b>Pre-Condition:</b> The Color parameter is only Yellow or Red.<br>
     * <b>Post-Condition:</b> Creates a Start Square.
     * @class WStartSquare
     * @param Color the color of the Square
     */
    public WStartSquare(int Color, StartSquare startSquare){
        super("Start");
        this.square = startSquare;
        setHorizontalAlignment(SwingConstants.CENTER);
        if (Color == YELLOW)
            setVerticalAlignment(SwingConstants.TOP);
        else
            setVerticalAlignment(SwingConstants.BOTTOM);
        setFont(new Font("Arial Black", Font.BOLD, 16));
        setSize(95, 85);
        setOpaque(true);
        setBackground(java.awt.Color.WHITE);
        if (Color == RED)
            setBorder(BorderFactory.createLineBorder(java.awt.Color.RED, 5));
        else
            setBorder(BorderFactory.createLineBorder(java.awt.Color.YELLOW, 5));
    }

    /**
     * Accessor method of {@code WStartSquare} class.<br>
     * <b>Post-Condition:</b> Returns the StartSquare that the WStartSquare represents.
     * @class WStartSquare
     */
    public StartSquare getSquare(){return square;}
}
