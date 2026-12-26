package SorryBoardGame.View.Components;

import SorryBoardGame.Model.Square.SlideSquare;
import SorryBoardGame.Model.Square.Square;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.net.URL;

public class WSquare extends JLabel {
    private final ClassLoader cldr;
    private final Square square;
    /**
     * Constructor of {@code WSquare} Class.<br>
     * <b>Post-Condition:</b> Creates a Square with a Black Border
     * used to represent the squares of the board.
     * @class WSquare
     */
    public WSquare(Square square, ClassLoader cldr){
        super();
        this.square = square;
        this.cldr = cldr;
        setSize(45, 50);
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        setOpaque(true);
        setBackground(Color.WHITE);
        if (square instanceof SlideSquare){
            URL ImageURL = cldr.getResource(((SlideSquare) square).getIcon());
            assert ImageURL != null;
            Image Image = new ImageIcon(ImageURL).getImage();
            setIcon(new ImageIcon(Image));
        }
    }

    public Square getSquare(){return square;}
}
