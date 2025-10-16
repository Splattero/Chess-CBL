package ui;

import javax.swing.*;

import Game.Controller;

public class ChessFrame extends JFrame {

    public ChessFrame(Controller game, ChessBoardPanel board) {

        setSize(800, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        add(new ChessBoardLabels(board));
        setVisible(true);

    }
}
