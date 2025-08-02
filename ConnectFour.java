import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ConnectFour extends JFrame {
    private final int ROWS = 6;
    private final int COLS = 7;
    private final JButton[] topButtons = new JButton[COLS];
    private final Cell[][] board = new Cell[ROWS][COLS];
    private boolean redTurn = true;
    private boolean gameOver = false;

    public ConnectFour() {
        setTitle("Connect Four Game");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 700);
        setLayout(new BorderLayout());

        
        JPanel topPanel = new JPanel(new GridLayout(1, COLS));
        for (int i = 0; i < COLS; i++) {
            final int col = i;
            topButtons[i] = new JButton("↓");
            topButtons[i].setFont(new Font("Arial", Font.BOLD, 20));
            topButtons[i].addActionListener(e -> dropDisc(col));
            topPanel.add(topButtons[i]);
        }
        add(topPanel, BorderLayout.NORTH);

        
        JPanel gridPanel = new JPanel(new GridLayout(ROWS, COLS));
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = new Cell();
                gridPanel.add(board[r][c]);
            }
        }
        add(gridPanel, BorderLayout.CENTER);

        
        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener(e -> resetGame());
        add(resetButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void dropDisc(int col) {
        if (gameOver) return;

        for (int row = ROWS - 1; row >= 0; row--) {
            if (board[row][col].isEmpty()) {
                board[row][col].setColor(redTurn ? Color.RED : Color.YELLOW);
                if (checkWin(row, col)) {
                    gameOver = true;
                    JOptionPane.showMessageDialog(this,
                            (redTurn ? "Red" : "Yellow") + " Wins!");
                }
                redTurn = !redTurn;
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Column is full!");
    }

    private boolean checkWin(int row, int col) {
        Color color = board[row][col].getColor();
        return checkDirection(row, col, 1, 0, color) 
            || checkDirection(row, col, 0, 1, color) 
            || checkDirection(row, col, 1, 1, color) 
            || checkDirection(row, col, 1, -1, color); 
    }

    private boolean checkDirection(int row, int col, int dRow, int dCol, Color color) {
        int count = 1;
        count += countDiscs(row, col, dRow, dCol, color);
        count += countDiscs(row, col, -dRow, -dCol, color);
        return count >= 4;
    }

    private int countDiscs(int row, int col, int dRow, int dCol, Color color) {
        int count = 0;
        for (int i = 1; i < 4; i++) {
            int r = row + i * dRow;
            int c = col + i * dCol;
            if (r >= 0 && r < ROWS && c >= 0 && c < COLS &&
                board[r][c].getColor() == color) {
                count++;
            } else {
                break;
            }
        }
        return count;
    }

    private void resetGame() {
        for (int r = 0; r < ROWS; r++)
            for (int c = 0; c < COLS; c++)
                board[r][c].clear();
        redTurn = true;
        gameOver = false;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ConnectFour::new);
    }
}

class Cell extends JPanel {
    private Color color = Color.WHITE;

    public Cell() {
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    public boolean isEmpty() {
        return color == Color.WHITE;
    }

    public void setColor(Color c) {
        color = c;
        repaint();
    }

    public Color getColor() {
        return color;
    }

    public void clear() {
        color = Color.WHITE;
        repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(color);
        g.fillOval(10, 10, getWidth() - 20, getHeight() - 20);
    }
}
