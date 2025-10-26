package ui;

import javax.swing.*;

import java.awt.*;
import Game.Controller;

/** Panel including the playing squares.
 */
public class ChessBoardPanel extends JPanel {
    
    private JButton[][] squares = new JButton[8][8];
    private Controller controller;

    public ChessBoardPanel(Controller controller) {
        this.controller = controller;
        setLayout(new GridLayout(8, 8));
        initSquares();
    }

    private void initSquares() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                JButton btn = new JButton();
                btn.setBackground(((j + i) % 2 == 0) ? Color.WHITE : Color.BLACK);

                final int row = j;
                final int col = i;
                
                btn.addActionListener(e -> controller.onSquareClicked(row, col));
                squares[i][j] = btn;
                add(btn);
            }
        }
    }

    public void setIcon(int x, int y, ImageIcon icon) {
        squares[y][x].setIcon(icon);
    }

    public void clearIcon(int x, int y) {
        squares[y][x].setIcon(null);
    }

    /** Executed when the game is over.
     */
    public void hideFrame() {
        SwingUtilities.getWindowAncestor(this).setVisible(false);
    }
}
