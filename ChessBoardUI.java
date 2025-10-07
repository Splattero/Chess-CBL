import java.awt.*;
import javax.swing.*;

public class ChessBoardUI {

    JFrame chessFrame = new JFrame();
    JPanel chessPanel = new JPanel(new GridLayout(9, 9));
    JPanel screenPanel = new JPanel(new GridBagLayout());
    JButton[][] chessSquares = new JButton[9][9];
    
    public ChessBoardUI() {
        chessFrame.setSize(900, 900);
        screenPanel.setSize(900, 900);
        chessPanel.setPreferredSize(new Dimension(600, 600));
        chessPanel.setMaximumSize(new Dimension(600, 600));
        chessPanel.setMinimumSize(new Dimension(600, 600));

        screenPanel.add(chessPanel);

        chessFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        chessFrame.setVisible(true);
        chessFrame.add(screenPanel);

        chessSquares[0][0] = new JButton();
        chessSquares[0][0].setBackground(Color.LIGHT_GRAY);
        chessPanel.add(chessSquares[0][0]);

        for (int k = 1; k < 9; k++) {
            chessSquares[0][k] = new JButton(String.valueOf(Character.toChars(64 + k)));
            chessPanel.add(chessSquares[0][k]);
        }

        for (int i = 1; i < 9; i++) {
            for (int j = 0; j < 8; j++) {
                if (j == 0) {
                    chessSquares[i][j] = new JButton(String.valueOf(String.valueOf(i)));
                    chessPanel.add(chessSquares[i][j]);
                }
                chessSquares[i][j] = new JButton();

                if ((i + j - 1) % 2 != 0) {
                    chessSquares[i][j].setBackground(Color.BLACK);
                    chessPanel.add(chessSquares[i][j]);
                } else {
                    chessSquares[i][j].setBackground(Color.WHITE);
                    chessPanel.add(chessSquares[i][j]);
                }
            }
        }
        
            chessSquares[2][7].setText("•");
    }
}
