package SorryBoardGame.Model.Square;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;

import static SorryBoardGame.Model.Resources.RED;

public class EndSlideSquare extends SlideSquare{
    /**
     * Constructor of {@code EndSlideSquare} Class.<br>
     * <b>Pre-Condition:</b> The correct color is given from {@code Resources} Class.<br>
     * <b>Post-Condition:</b> Initializes a Slider Square that represents the end of the slider.
     * @class EndSlideSquare
     * @param Color the Color of the Slide Square
     */
    public EndSlideSquare(int Color, int position){
        super(Color, position);
    }

    /**
     * Accessor method of {@code EndSlideSquare} Class.<br>
     * <b>Post-Condition:</b> Returns a String with the path to the icon of the slide part according to its color.
     * @class EndSlideSquare
     */
    @Override
    public String getIcon(){return "SorryBoardGame/Assets/slides/" + getIconColor() + "SlideEnd.png";}

    /**
     * Transformer method of {@code EndSlideSquare} Class.<br>
     * <b>Post-Condition:</b> Inserts a Pawn into the EndSlideSquare.
     * @class EndSlideSquare
     * @param pawn the pawn to be placed in the EndSlideSquare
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
        pawn.setStatus(true);
    }
}
