package ui;

import java.awt.Color;
import java.io.File;

import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import Game.Controller;
import Model.FiguresInit;
import ui.ChessBoardPanel;
import ui.ChessFrame;
import Model.FiguresInit;

public class EntryScreen extends JFrame{
    JPanel panel = new JPanel();
    JButton btn = new JButton("New Game");

    public EntryScreen() {

        String basePath = System.getProperty("user.dir") +
                File.separator + "assets" + File.separator + "bg.png";
        setSize(800, 800);
        btn.addActionListener(e -> newGameClicked());
        panel.add(btn);
        add(panel);
        setVisible(true);
    }

    private void newGameClicked() {
        setVisible(false);
        FiguresInit figures = new FiguresInit();
        Controller controller = new Controller(figures);
        ChessBoardPanel boardButtons = new ChessBoardPanel(controller);
        controller.setBoard(boardButtons);
        new ChessFrame(controller, boardButtons);
    }

}
