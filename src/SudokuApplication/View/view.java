package SudokuApplication.View;

import SudokuApplication.Controller.controller;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ContainerEvent;
import java.awt.event.ContainerListener;

public class view extends JFrame {
    private JPanel panel;
    private final JTextArea[][] textbox = new JTextArea[9][9];

    public view(int[][] board, controller controller){
        JOptionPane.showMessageDialog(null,
                "Welcome: to Play just fill the missing squares\n" +
                        "until the whole board is filled, after that press Solve and\n" +
                        "see if you got it right, if you want to reset\n" +
                        "just do so by pressing the Reset button.\n\n Have fun!",
                "Sudoku Game", JOptionPane.INFORMATION_MESSAGE);
        setTitle("Sudoku");
        setBounds(400,300,600,500);
        setLayout(new BorderLayout());
        addLabels(board);
        JButton Solve = new JButton("Solve");
        Solve.addActionListener(e -> controller.solve());
        Solve.setLocation(450, 300);
        Solve.setSize(new Dimension(40, 30));

        JButton Reset = new JButton("Reset");
        Reset.addActionListener(e -> controller.reset());
        Reset.setLocation(450, 260);
        Reset.setSize(new Dimension(40, 30));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(Reset);
        buttonPanel.add(Solve);
        add(buttonPanel, BorderLayout.SOUTH);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void updateview(int[][] board){
        remove(panel);
        addLabels(board);
        revalidate();
        repaint();
    }

    public boolean hasallfilled(int[][] board){
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (textbox[i][j].getText().isEmpty()){
                    return false;
                }
            }
        }
        return true;
    }

    public void updateLabels(int[][] board){
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (!textbox[i][j].getText().isEmpty()){
                    board[i][j] = Integer.parseInt(textbox[i][j].getText());
                }
            }
        }
    }

    private void addLabels(int[][] board) {
        panel = new JPanel(new GridLayout(9,9, 3, 3));
        for (int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                if (board[i][j] == 0)
                    textbox[i][j] = new JTextArea("");
                else{
                    textbox[i][j] = new JTextArea(String.valueOf(board[i][j]));
                    textbox[i][j].setEditable(false);
                }
                textbox[i][j].setBorder(new LineBorder(Color.BLACK));
                panel.add(textbox[i][j]);
                panel.setVisible(true);
                add(panel, BorderLayout.CENTER);
            }
        }
    }
}
