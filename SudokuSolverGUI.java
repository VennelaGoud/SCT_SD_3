import java.awt.*;
import javax.swing.*;

public class SudokuSolverGUI extends JFrame {

    private JTextField[][] cells = new JTextField[9][9];
    private JButton solveButton, clearButton;

    public SudokuSolverGUI() {
        setTitle("Sudoku Solver");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel gridPanel = new JPanel(new GridLayout(9, 9));

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                cells[i][j] = new JTextField();
                cells[i][j].setHorizontalAlignment(JTextField.CENTER);
                cells[i][j].setFont(new Font("Arial", Font.BOLD, 20));
                gridPanel.add(cells[i][j]);
            }
        }

        JPanel buttonPanel = new JPanel();

        solveButton = new JButton("Solve");
        clearButton = new JButton("Clear");

        buttonPanel.add(solveButton);
        buttonPanel.add(clearButton);

        add(gridPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        solveButton.addActionListener(e -> solveSudoku());
        clearButton.addActionListener(e -> clearGrid());

        setVisible(true);
    }

    private void solveSudoku() {
        int[][] board = new int[9][9];

        try {
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    String text = cells[i][j].getText().trim();
                    board[i][j] = text.isEmpty() ? 0 : Integer.parseInt(text);
                }
            }

            if (solve(board)) {
                for (int i = 0; i < 9; i++) {
                    for (int j = 0; j < 9; j++) {
                        cells[i][j].setText(String.valueOf(board[i][j]));
                    }
                }
                JOptionPane.showMessageDialog(this, "Sudoku Solved!");
            } else {
                JOptionPane.showMessageDialog(this, "No Solution Exists!");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Enter only numbers 1-9",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean solve(int[][] board) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {

                if (board[row][col] == 0) {

                    for (int num = 1; num <= 9; num++) {

                        if (isValid(board, row, col, num)) {

                            board[row][col] = num;

                            if (solve(board))
                                return true;

                            board[row][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValid(int[][] board, int row, int col, int num) {

        for (int x = 0; x < 9; x++) {
            if (board[row][x] == num)
                return false;
        }

        for (int x = 0; x < 9; x++) {
            if (board[x][col] == num)
                return false;
        }

        int startRow = row - row % 3;
        int startCol = col - col % 3;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[startRow + i][startCol + j] == num)
                    return false;
            }
        }

        return true;
    }

    private void clearGrid() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                cells[i][j].setText("");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SudokuSolverGUI());
    }
}