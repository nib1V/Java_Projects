package SudokuApplication.Model;

import java.util.Random;

public class SudokuBoard {

    private static final int BOARD_SIZE = 9;
    public static final int SUBSECTION_SIZE = 3;
    private static final int BOARD_START_INDEX = 0;

    private static final int NO_VALUE = 0;
    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 9;

    public int[][] CopyBoard(int[][] board){
        int[][] newbrd = new int[9][9];
        for (int row = BOARD_START_INDEX; row < BOARD_SIZE; row++) {
            for (int column = BOARD_START_INDEX; column < BOARD_SIZE; column++) {
                newbrd[row][column] = board[row][column];
            }
        }
        return newbrd;
    }

    public boolean isValidBoard(int[][] brd){
        //Checking Rows
        for (int row = BOARD_START_INDEX; row < BOARD_SIZE; row++){
            for (int column = BOARD_START_INDEX; column < BOARD_SIZE; column++){
                if (!(brd[row][column] >= NO_VALUE && brd[row][column] <= MAX_VALUE)) return false;

                for(int k = BOARD_START_INDEX; k < column; k++) {
                    if (brd[row][k] == brd[row][column] && brd[row][k] != NO_VALUE) return false;
                }
            }
        }

        //Checking Columns
        for (int column = BOARD_START_INDEX; column < BOARD_SIZE; column++){
            for (int row = BOARD_START_INDEX; row < BOARD_SIZE; row++){
                if (!(brd[row][column] >= NO_VALUE && brd[row][column] <= MAX_VALUE)) return false;

                for(int k = BOARD_START_INDEX; k < row; k++) {
                    if (brd[k][column] == brd[row][column] && brd[k][column] != NO_VALUE) return false;
                }
            }
        }

        //Checking Subsections
        for (int row = BOARD_START_INDEX; row < BOARD_SIZE; row+=SUBSECTION_SIZE){
            for (int column = BOARD_START_INDEX; column < BOARD_SIZE; column+=SUBSECTION_SIZE){
                for(int rowi = row; rowi < row + SUBSECTION_SIZE; rowi++){
                    for(int columni = column; columni < column + SUBSECTION_SIZE; columni++){
                        for (int k = column; k < column + SUBSECTION_SIZE; k++)
                            for (int j = row; j < row + SUBSECTION_SIZE; j++)
                                if ((brd[rowi][columni] != NO_VALUE) && (brd[rowi][columni] == brd[j][k]) && (columni != k) && (rowi != j)) return false;
                    }
                }
            }
        }

        return true;
    }

    public boolean solve(int[][] board){
        BackTrackingAlgorithm solver = new BackTrackingAlgorithm();
        if (!isValidBoard(board)) {
            return false;
        }
        return solver.solve(board);
    }

    public int[][] EmptyBoard(int x){
        int[][] board = new int[BOARD_SIZE][BOARD_SIZE];
        for (int row = BOARD_START_INDEX; row < BOARD_SIZE; row++){
            for(int column = BOARD_START_INDEX; column < BOARD_SIZE; column++){
                Random randomGenerator = new Random();
                int randomInt = randomGenerator.nextInt(MAX_VALUE-MIN_VALUE+1) + MIN_VALUE;
                board[row][column] = randomInt;
            }
        }
        for (int i = 0; i < x;){
            Random ran = new Random();
            int index = ran.nextInt(81);
            int row = index / BOARD_SIZE;
            int column = index % BOARD_SIZE;
            if (board[row][column] != 0 ) {
                board[row][column] = 0;
                i++;
            }
        }
        return board;
    }
}
