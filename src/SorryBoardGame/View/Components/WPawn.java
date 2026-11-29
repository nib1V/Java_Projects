package SorryBoardGame.View.Components;

import SorryBoardGame.Model.Pawn;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

import static SorryBoardGame.Model.Resources.YELLOW;

public class WPawn extends JButton {

    /**
     * Constructor of {@code WPawn} Class.<br>
     * <b>Pre-Condition:</b> The given Pawn has not been used to make another pawn button.<br>
     * <b>Post-Condition:</b> Creates a Pawn with a Black Border and an Icon according to the
     * Number of the Pawn and the Color of The Player.
     * @class WPawn
     * @param pawn the Pawn to be displayed on the button
     */
    public WPawn(Pawn pawn){
        super();
        setBorder(new LineBorder(Color.BLACK));
        if (pawn.getColor() == YELLOW)
            setIcon(new ImageIcon("SorryBoardGame/Assets/pawns/yellow" + pawn.getName() + ".png"));
        else
            setIcon(new ImageIcon("SorryBoardGame/Assets/pawns/red" + pawn.getName() + ".png"));
    }
}
