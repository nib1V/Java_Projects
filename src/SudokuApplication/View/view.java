package SudokuApplication.View;

import SudokuApplication.Controller.controller;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class view extends JFrame {
    private JPanel panel;

    public view(int[][] board, controller controller){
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

    private void addLabels(int[][] board) {
        panel = new JPanel(new GridLayout(9,9, 3, 3));
        for (int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                JLabel label;
                if (board[i][j] == 0)
                    label = new JLabel("");
                else
                    label = new JLabel(String.valueOf(board[i][j]));
                label.setBorder(new LineBorder(Color.BLACK));
                panel.add(label);
                panel.setVisible(true);
                add(panel, BorderLayout.CENTER);
            }
        }
    }
}
