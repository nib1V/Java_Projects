package SorryBoardGame.View.Components;

import SorryBoardGame.Model.Square.SlideSquare;
import SorryBoardGame.Model.Square.Square;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class WSquare extends JLabel {

    /**
     * Constructor of {@code WSquare} Class.<br>
     * <b>Post-Condition:</b> Creates a Square with a Black Border
     * used to represent the squares of the board.
     * @class WSquare
     */
    public WSquare(Square square){
        super();
        setSize(50, 50);
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        setBackground(Color.WHITE);
        if (square instanceof SlideSquare){
            setIcon(new ImageIcon(((SlideSquare) square).getIcon()));
        }
    }
}
