package SorryBoardGame.View.Components;

import SorryBoardGame.Model.Square.HomeSquare;
import javax.swing.*;
import java.awt.*;
import static SorryBoardGame.Model.Resources.RED;
import static SorryBoardGame.Model.Resources.YELLOW;

public class WHomeSquare extends JLabel {
    private final HomeSquare square;
    /**
     * Constructor of {@code WHomeSquare} Class.<br>
     * <b>Pre-Condition:</b> The Color parameter is only Yellow or Red.<br>
     * <b>Post-Condition:</b> Creates a Home Square
     * @class WHomeSquare
     * @param Color the color of the Square
     */
    public WHomeSquare(int Color, HomeSquare homeSquare){
        super("Home");
        this.square = homeSquare;
        if (Color == YELLOW)
            setVerticalAlignment(SwingConstants.TOP);
        else
            setVerticalAlignment(SwingConstants.BOTTOM);
        setHorizontalAlignment(SwingConstants.CENTER);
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
     * Accessor method of {@code WHomeSquare} class.<br>
     * <b>Post-Condition:</b> Returns the square that the WHomeSquare represents.
     * @class WHomeSquare
     */
    public HomeSquare getSquare(){return square;}
}
