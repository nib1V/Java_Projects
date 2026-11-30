package SudokuApplication.Controller;

import SudokuApplication.Model.SudokuBoard;
import SudokuApplication.View.view;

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
        brd.solve(board);
        v.updateview(board);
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
