package SorryBoardGame.Model.Square;

import SorryBoardGame.Model.Board;
import SorryBoardGame.Model.Pawn;
import SorryBoardGame.Model.Player;

import static SorryBoardGame.Model.Resources.RED;

public class StartSlideSquare extends SlideSquare{
    /**
     * Constructor of {@code StartlideSquare} Class.<br>
     * <b>Pre-Condition:</b> The correct color is given from {@code Resources} Class.<br>
     * <b>Post-Condition:</b> Initializes a Slider Square that represents the start of the slider.
     * @class StartSlideSquare
     * @param Color the Color of the Slide Square
     */
    public StartSlideSquare(int Color, int position){
        super(Color, position);
    }

    /**
     * Accessor method of {@code StartSlideSquare} Class.<br>
     * <b>Post-Condition:</b> Returns a String with the path to the icon of the slide part according to its color.
     * @class StartSlideSquare
     */
    @Override
    public String getIcon(){return "SorryBoardGame/Assets/slides/" + getIconColor() + "SlideStart.png";}

    /**
     * Transformer method of {@code StartSlideSquare} Class.<br>
     * <b>Post-Condition:</b> Inserts a Pawn into the StartSlideSquare.
     * @class StartSlideSquare
     * @param pawn the pawn to be placed in the StartSlideSquare
     */
    @Override
    public void setPawn(Pawn pawn, Board board) {
        Player player;
        if (board.getPlayers()[0].getPawn(0) == pawn ||
                board.getPlayers()[0].getPawn(1) == pawn) player = board.getPlayers()[1];
        else player = board.getPlayers()[0];

        if (getColor() == pawn.getColor()){
            if (hasPawn()){
                Pawn p = getPawn();
                Square start = board.getStart(player);
                p.setCurrSquare(start);
                p.setExactPosition(0);
                p.setStatus(false);
                start.setPawn(p, board);
                setHasPawn(false);
            }
            super.setPawn(pawn, board);
            setHasPawn(true);
            pawn.setStatus(true);   //Don't know if it's needed here
        }
        else {
            Square s = this;
            int pos = pawn.getPosition();

            while (!(s instanceof EndSlideSquare)){
                if (s.hasPawn()){
                    Pawn p = s.getPawn();
                    Square start;
                    if (player.getColor() == RED)
                        start = board.getRedStart();
                    else
                        start = board.getYellowStart();
                    //Check so that you don't delete your own pawns
                    if (p.getColor() != pawn.getColor()){
                        p.setCurrSquare(start);
                        p.setExactPosition(0);
                        p.setStatus(false);
                        start.setPawn(p, board);
                        s.setHasPawn(false);
                    }
                }
                pos++;
                for (int i = 0; i < 16; i++) {
                    for (int j = 0; j < 16; j++) {
                        if (board.getSquares()[i][j].getPosition() == pos){
                            s = board.getSquares()[i][j];
                            break;
                        }
                    }
                }
            }

            if (!s.hasPawn() || s.getPawn().getColor() != pawn.getColor()){
                s.setPawn(pawn, board);
                pawn.setCurrSquare(s);                      //Something is wrong here
                pawn.setExactPosition(s.getPosition());
                pawn.setStatus(true);   //Don't know if it's needed here
            }
            //Maybe something is needed here
        }
    }
}
