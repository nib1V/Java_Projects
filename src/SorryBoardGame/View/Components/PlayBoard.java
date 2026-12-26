package SorryBoardGame.View.Components;

import SorryBoardGame.Controller.controller;
import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class PlayBoard extends JLayeredPane{
    private final WSquare[][] squares;
    private final WHomeSquare[] homeSquares;
    private final WStartSquare[] startSquares;
    private final WSafetyZoneSquare[] safetyZoneSquares;
    private final WPawn[] pawns;
    private final controller controller;
    private final ClassLoader cldr;

    /**
     * Constructor of the {@code PlayBoard} Class.<br>
     * <b>Pre-Condition:</b> The given array of squares is correct.
     * <b>Post-Condition:</b> Initializes the main graphic of the GameWindow.
     */
    public PlayBoard(controller controller, WSquare[][] squares, WStartSquare[] startSquares,
                     WHomeSquare[] homeSquares, WSafetyZoneSquare[] safetyZoneSquares, WPawn[] pawns, ClassLoader cldr){
        super();
        this.squares = squares;
        this.startSquares = startSquares;
        this.homeSquares = homeSquares;
        this.safetyZoneSquares = safetyZoneSquares;
        this.pawns = pawns;
        this.controller = controller;
        this.cldr = cldr;

        UpdateBoard();
        addLogo();

        setBounds(0, 0, 694, 740);
        setOpaque(false);
    }

    public void UpdateBoard(){
        addSquares();
        addStarts();
        addHomes();
        addSafetyZones();
        revalidate();
        repaint();
    }

    public void addLogo() {
        URL logoImageURL = cldr.getResource("SorryBoardGame/Assets/sorryImage.png");
        assert logoImageURL != null;
        Image logoImage = new ImageIcon(logoImageURL).getImage();
        logoImage = logoImage.getScaledInstance(300, 100, java.awt.Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(logoImage));
        logo.setBounds(0, 5, 700, 740);
        add(logo, JLayeredPane.PALETTE_LAYER);
    }

    /**
     * Transformer method of {@code PlayBoard} Class.<br>
     * <b>Post-Condition:</b> Adds the squares of the board to the pane accordingly.
     * @class PlayBoard
     */
    public void addSquares() {
        JPanel squares = new JPanel(new GridLayout(16, 16));
        squares.setBounds(0, 5, 700, 740);
        for(int i = 0; i < 16; i++){
            for (int j = 0; j < 16; j++){
                if (this.squares[i][j].getSquare().hasPawn()){
                    for(int k = 0; k < 5; k++){                                 //Check this later too
                        if (pawns[i].getPawn() == this.squares[i][j].getSquare().getPawn()){
                            squares.add(pawns[i]);
                        }
                    }
                }
                else squares.add(this.squares[i][j]);
            }
        }
        squares.setBackground(Color.CYAN);
        add(squares, JLayeredPane.DEFAULT_LAYER);
    }

    /**
     * Transformer method of {@code PlayBoard} Class.<br>
     * <b>Post-Condition:</b> Adds the safety zone squares of the board to the pane accordingly.
     * @class PlayBoard
     */
    public void addSafetyZones(){
        //Adding Yellow's Safety zone squares
        safetyZoneSquares[0].setBounds(564, 650, 45, 50);
        add(safetyZoneSquares[0], JLayeredPane.PALETTE_LAYER);

        safetyZoneSquares[1].setBounds(564, 600, 45, 50);
        add(safetyZoneSquares[1], JLayeredPane.PALETTE_LAYER);

        safetyZoneSquares[2].setBounds(564, 550, 45, 50);
        add(safetyZoneSquares[2], JLayeredPane.PALETTE_LAYER);

        safetyZoneSquares[3].setBounds(564, 500, 45, 50);
        add(safetyZoneSquares[3], JLayeredPane.PALETTE_LAYER);

        safetyZoneSquares[4].setBounds(564, 450, 45, 50);
        add(safetyZoneSquares[4], JLayeredPane.PALETTE_LAYER);

        //Adding Red's Safety zone squares
        safetyZoneSquares[5].setBounds(91, 53, 45, 50);
        add(safetyZoneSquares[5], JLayeredPane.PALETTE_LAYER);

        safetyZoneSquares[6].setBounds(91, 103, 45, 50);
        add(safetyZoneSquares[6], JLayeredPane.PALETTE_LAYER);

        safetyZoneSquares[7].setBounds(91, 153, 45, 50);
        add(safetyZoneSquares[7], JLayeredPane.PALETTE_LAYER);

        safetyZoneSquares[8].setBounds(91, 203, 45, 50);
        add(safetyZoneSquares[8], JLayeredPane.PALETTE_LAYER);

        safetyZoneSquares[9].setBounds(91, 253, 45, 50);
        add(safetyZoneSquares[9], JLayeredPane.PALETTE_LAYER);

    }

    /**
     * Transformer method of {@code PlayBoard} Class.<br>
     * <b>Post-Condition:</b> Adds the start squares of the board to the pane accordingly.
     * @class PlayBoard
     */
    public void addStarts() {
        startSquares[0].setBounds(454, 610, 95, 85);
        add(startSquares[0], JLayeredPane.PALETTE_LAYER);

        if(startSquares[0].getSquare().hasPawn()){  //Checking in the Yellow StartSquare
            if(startSquares[0].getSquare().hasPawn1()){
                if (startSquares[0].getSquare().getPawns()[0] == pawns[0].getPawn()){
                    pawns[0].setBounds(459, 640, 40, 40);
                    add(pawns[0], JLayeredPane.MODAL_LAYER);
                }
                if (startSquares[0].getSquare().getPawns()[0] == pawns[1].getPawn()){
                    pawns[1].setBounds(459, 640, 40, 40);
                    add(pawns[1], JLayeredPane.MODAL_LAYER);
                }
            }
            if(startSquares[0].getSquare().hasPawn2()){
                if (startSquares[0].getSquare().getPawns()[1] == pawns[0].getPawn()){
                    pawns[0].setBounds(503, 640, 40, 40);
                    add(pawns[0], JLayeredPane.MODAL_LAYER);
                }
                if (startSquares[0].getSquare().getPawns()[1] == pawns[1].getPawn()){
                    pawns[1].setBounds(503, 640, 40, 40);
                    add(pawns[1], JLayeredPane.MODAL_LAYER);
                }
            }
        }

        startSquares[1].setBounds(150, 54, 95, 85);
        add(startSquares[1], JLayeredPane.PALETTE_LAYER);

        if(startSquares[1].getSquare().hasPawn()){          //Checking in the Red StartSquare
            if(startSquares[1].getSquare().hasPawn1()){
                if (startSquares[1].getSquare().getPawns()[0] == pawns[2].getPawn()){
                    pawns[2].setBounds(156, 69, 40, 40);
                    add(pawns[2], JLayeredPane.MODAL_LAYER);
                }
                if (startSquares[1].getSquare().getPawns()[0] == pawns[3].getPawn()){
                    pawns[3].setBounds(156, 69, 40, 40);
                    add(pawns[3], JLayeredPane.MODAL_LAYER);
                }
            }
            if(startSquares[1].getSquare().hasPawn2()){
                if (startSquares[1].getSquare().getPawns()[1] == pawns[2].getPawn()){
                    pawns[2].setBounds(200, 69, 40, 40);
                    add(pawns[2], JLayeredPane.MODAL_LAYER);
                }
                if (startSquares[1].getSquare().getPawns()[1] == pawns[3].getPawn()){
                    pawns[3].setBounds(200, 69, 40, 40);
                    add(pawns[3], JLayeredPane.MODAL_LAYER);
                }
            }
        }
    }

    /**
     * Transformer method of {@code PlayBoard} Class.<br>
     * <b>Post-Condition:</b> Adds the home squares of the board to the pane accordingly.
     * @class PlayBoard
     */
    public void addHomes() {
        homeSquares[0].setBounds(537, 365, 95, 85);
        add(homeSquares[0], JLayeredPane.PALETTE_LAYER);

        if(homeSquares[0].getSquare().hasPawn()){
            if(homeSquares[0].getSquare().hasPawn1()) {
                if (homeSquares[0].getSquare().getPawns()[0] == pawns[0].getPawn()) {
                    pawns[0].setBounds(542, 395, 40, 40);
                    add(pawns[0], JLayeredPane.MODAL_LAYER);
                }
                if (homeSquares[0].getSquare().getPawns()[0] == pawns[1].getPawn()) {
                    pawns[1].setBounds(542, 395, 40, 40);
                    add(pawns[1], JLayeredPane.MODAL_LAYER);
                }
            }
            if (homeSquares[0].getSquare().hasPawn2()) {
                if (homeSquares[0].getSquare().getPawns()[1] == pawns[0].getPawn()) {
                    pawns[0].setBounds(587, 395, 40, 40);
                    add(pawns[0], JLayeredPane.MODAL_LAYER);
                }
                if (homeSquares[0].getSquare().getPawns()[1] == pawns[1].getPawn()) {
                    pawns[1].setBounds(587, 395, 40, 40);
                    add(pawns[1], JLayeredPane.MODAL_LAYER);
                }
            }
        }
        homeSquares[1].setBounds(65, 303, 95, 85);
        add(homeSquares[1], JLayeredPane.PALETTE_LAYER);

        if (homeSquares[1].getSquare().hasPawn()){
            if(homeSquares[1].getSquare().hasPawn1()) {
                if (homeSquares[1].getSquare().getPawns()[0] == pawns[2].getPawn()) {
                    pawns[2].setBounds(70, 320, 40, 40);
                    add(pawns[2], JLayeredPane.MODAL_LAYER);
                }
                if (homeSquares[1].getSquare().getPawns()[0] == pawns[3].getPawn()) {
                    pawns[3].setBounds(70, 320, 40, 40);
                    add(pawns[3], JLayeredPane.MODAL_LAYER);
                }
            }
            if (homeSquares[1].getSquare().hasPawn2()) {
                if (homeSquares[1].getSquare().getPawns()[1] == pawns[2].getPawn()) {
                    pawns[2].setBounds(115, 320, 40, 40);
                    add(pawns[2], JLayeredPane.MODAL_LAYER);
                }
                if (homeSquares[1].getSquare().getPawns()[1] == pawns[3].getPawn()) {
                    pawns[3].setBounds(115, 320, 40, 40);
                    add(pawns[3], JLayeredPane.MODAL_LAYER);
                }
            }
        }
    }

//    if(startSquares[0].getSquare().hasPawn()){  //Checking in the Yellow StartSquare
//        if(startSquares[0].getSquare().hasPawn1()){
//            pawns[0].setBounds(459, 640, 40, 40);
//            add(pawns[0], JLayeredPane.MODAL_LAYER);
//        }
//        if(startSquares[0].getSquare().hasPawn2()){
//            pawns[1].setBounds(503, 640, 40, 40);
//            add(pawns[1], JLayeredPane.MODAL_LAYER);
//        }
//    }

//    if(startSquares[1].getSquare().hasPawn()){          //Checking in the Red StartSquare
//        if(startSquares[1].getSquare().hasPawn1()){
//            pawns[2].setBounds(156, 69, 40, 40);
//            add(pawns[2], JLayeredPane.MODAL_LAYER);
//        }
//        if(startSquares[1].getSquare().hasPawn2()){
//            pawns[3].setBounds(200, 69, 40, 40);
//            add(pawns[3], JLayeredPane.MODAL_LAYER);
//        }
//    }

//    /**
//     * Transformer method of {@code PlayBoard} Class.<br>
//     * <b>Post-Condition:</b> Adds the pawns of the board to the pane accordingly.
//     * @class PlayBoard
//     */
//    public void addPawns() {
//        pawns[0].setBounds(459, 640, 40, 40);
//        pawns[1].setBounds(503, 640, 40, 40);
//        add(pawns[0], JLayeredPane.MODAL_LAYER);
//        add(pawns[1], JLayeredPane.MODAL_LAYER);
//
//        pawns[2].setBounds(156, 69, 40, 40);
//        pawns[3].setBounds(200, 69, 40, 40);
//        add(pawns[2], JLayeredPane.MODAL_LAYER);
//        add(pawns[3], JLayeredPane.MODAL_LAYER);
//    }
}
