package SorryBoardGame.Model.Square;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;

import static SorryBoardGame.Model.Resources.RED;

public class InternalSlideSquare extends SlideSquare{
    /**
     * Constructor of {@code InternalSlideSquare} Class.<br>
     * <b>Pre-Condition:</b> The correct color is given from {@code Resources} Class.<br>
     * <b>Post-Condition:</b> Initializes a Slider Square that represents the inside of the slider.
     * @class InternalSlideSquare
     * @param Color the Color of the Slide Square
     */
    public InternalSlideSquare(int Color, int position){
        super(Color, position);
    }

    /**
     * Accessor method of {@code InternalSlideSquare} Class.<br>
     * <b>Post-Condition:</b> Returns a String with the path to the icon of the slide part according to its color.
     * @class InternalSlideSquare
     */
    @Override
    public String getIcon(){return "SorryBoardGame/Assets/slides/" + getIconColor() + "SlideMedium.png";}

    /**
     * Transformer method of {@code InternalSlideSquare} Class.<br>
     * <b>Post-Condition:</b> Inserts a Pawn into the InternalSlideSquare.
     * @class InternalSlideSquare
     * @param pawn the pawn to be placed in the InternalSlideSquare
     */
    @Override
    public void setPawn(Pawn pawn, Board board) {
        if (hasPawn()){
            Player player;
            if (board.getPlayers()[0].getPawn(0) == pawn ||
                    board.getPlayers()[0].getPawn(1) == pawn) player = board.getPlayers()[0];
            else player = board.getPlayers()[1];

            Pawn p = getPawn();
            Square start;
            if (player.getColor() == RED)
                start = board.getRedStart();
            else
                start = board.getYellowStart();
            p.setCurrSquare(start);
            p.setExactPosition(0);
            p.setStatus(false);
            start.setPawn(p, board);
        }
        super.setPawn(pawn, board);
        setHasPawn(true);
        pawn.setStatus(true);   //Don't know if it's needed here
    }
}
