package ui;

import javax.swing.*;
import java.awt.*;

/** Panel including the playing board and the square identification labels.
 */
public class ChessBoardLabels extends JPanel {
    
    public ChessBoardLabels(ChessBoardPanel board) {
        
        setLayout(new BorderLayout());
        // Add top letter labels
        JPanel top = new JPanel(new GridLayout(1, 9));
        for (int i = 65; i <= 72; i++) {
            //ASCII
            top.add(new JLabel(String.valueOf((char) i), SwingConstants.CENTER));
        }
        // Add side number labels
        JPanel left = new JPanel(new GridLayout(8, 1));
        for (int i = 1; i <= 8; i++) {
            left.add(new JLabel(String.valueOf(i), SwingConstants.CENTER));
        }

        add(top, BorderLayout.NORTH);
        add(left, BorderLayout.WEST);
        add(board, BorderLayout.CENTER);
    }
}
