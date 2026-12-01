package SudokuApplication.Controller;

import SudokuApplication.Model.SudokuBoard;
import SudokuApplication.View.view;

import javax.swing.*;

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
                JOptionPane.showMessageDialog(null,
                        "Sorry: the board you filled wasn't valid!\n" +
                                "The correct board will appear once this popup is closed.",
                        "Sudoku Message",
                        JOptionPane.ERROR_MESSAGE);
                v.updateview(oldBoard);
            }
            else {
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
