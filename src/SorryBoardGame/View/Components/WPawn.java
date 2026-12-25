package SorryBoardGame.View.Components;

import SorryBoardGame.Model.Pawn;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

import static SorryBoardGame.Model.Resources.YELLOW;

public class WPawn extends JButton {
    private ClassLoader cldr;
    /**
     * Constructor of {@code WPawn} Class.<br>
     * <b>Pre-Condition:</b> The given Pawn has not been used to make another pawn button.<br>
     * <b>Post-Condition:</b> Creates a Pawn with a Black Border and an Icon according to the
     * Number of the Pawn and the Color of The Player.
     * @class WPawn
     * @param pawn the Pawn to be displayed on the button
     */
    public WPawn(Pawn pawn, ClassLoader cldr){
        super();
        this.cldr = cldr;
        setSize(43, 48);
        setOpaque(true);
        setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        if (pawn.getColor() == YELLOW) {
            URL imageURL = cldr.getResource("SorryBoardGame/Assets/pawns/yellow" + pawn.getName() + ".png");
            assert imageURL != null;
            Image image = new ImageIcon(imageURL).getImage();
            image = image.getScaledInstance(43, 48, java.awt.Image.SCALE_SMOOTH);
            setIcon(new ImageIcon(image));
        }
        else {
            URL imageURL = cldr.getResource("SorryBoardGame/Assets/pawns/red" + pawn.getName() + ".png");
            assert imageURL != null;
            Image image = new ImageIcon(imageURL).getImage();
            image = image.getScaledInstance(43, 48, java.awt.Image.SCALE_SMOOTH);
            setIcon(new ImageIcon(image));
            setIcon(new ImageIcon());
        }
    }
}
