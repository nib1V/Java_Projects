package SudokuApplication.Controller;

import SudokuApplication.Model.SudokuBoard;
import SudokuApplication.View.view;
import org.jfugue.Player;
import javax.sound.midi.InvalidMidiDataException;
import javax.swing.*;
import java.io.File;
import java.io.IOException;

public class controller {
    private final SudokuBoard brd;
    private int[][] board;
    private final view v;

    public controller(){
        brd = new SudokuBoard();
        do board = brd.EmptyBoard(65);
        while (!brd.isValidBoard(board));
        v = new view(board, this);
    }

    public void solve(){
        int[][] oldBoard = brd.CopyBoard(board);
        brd.solve(oldBoard);
        v.updateLabels(board);
        if (!v.hasallfilled(board)){
            JOptionPane.showMessageDialog(null,
                    "Remainder: fill the whole board!",
                    "Sudoku Message",
                    JOptionPane.WARNING_MESSAGE);
        }
        else{
            if (!brd.solve(board)){
                String path = "src/SudokuApplication/Sounds/Extremely loud Buzzer sound effect-edited.mid";
//                MusicThread m = new MusicThread(path);
//                m.start();
                JOptionPane.showMessageDialog(null,
                        "Sorry: the board you filled wasn't valid!\n" +
                                "The correct board will appear once this popup is closed.",
                        "Sudoku Message",
                        JOptionPane.ERROR_MESSAGE);
                v.updateview(oldBoard);
            }
            else {
                String path = "src/SudokuApplication/Sounds/correct-ding-sound-effect-hd_8d5UMtqt-edited.mid";
//                MusicThread m = new MusicThread(path);
//                m.start();
                JOptionPane.showMessageDialog(null,
                        "Nicely Done!",
                        "Correct Sudoku Board",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    public void reset(){
        do board = brd.EmptyBoard(65);
        while (!brd.isValidBoard(board));
        v.updateview(board);
    }

    public static void main(String[] args){
        controller c = new controller();
    }
}

class MusicThread extends Thread implements Runnable{
    private final String path;
    Player p = new Player();
    MusicThread(String path){this.path = path;}
    @Override
    public void run() {
        try {
            p.playMidiDirectly(new File(path));
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InvalidMidiDataException e) {
            throw new RuntimeException(e);
        }
    }
}
