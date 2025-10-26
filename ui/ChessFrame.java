package ui;

import java.awt.BorderLayout;

import javax.swing.*;

import Game.Controller;
import Model.FiguresInit;

/** The main game frame including the labeled board and the "New Game" button.
 */
public class ChessFrame extends JFrame {

    public ChessFrame(Controller game, ChessBoardPanel board) {

        setSize(800, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        //Top panel containing the "New Game" button
        JPanel newGamePanel = new JPanel();
        JButton btn = new JButton("New Game");
        btn.addActionListener(e -> newGameClicked());
        if (game.colorOfPlayer == null) {
            newGamePanel.add(btn);
        }

        add(newGamePanel, BorderLayout.NORTH);
        add(new ChessBoardLabels(board), BorderLayout.CENTER);

        setVisible(true);
    }

    private void newGameClicked() {
        this.dispose();
        FiguresInit figures = new FiguresInit();
        Controller controller = new Controller(figures);
        ChessBoardPanel boardButtons = new ChessBoardPanel(controller);
        controller.setBoard(boardButtons);
        new ChessFrame(controller, boardButtons);
    }
}
