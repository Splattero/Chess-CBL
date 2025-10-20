package ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import Game.Controller;
import Model.FiguresInit;

public class EntryScreen extends JFrame{
    public EntryScreen() {
        String basePath = System.getProperty("user.dir") +
                File.separator + "assets" + File.separator + "bg.png";
        BackgroundPanel panel = new BackgroundPanel(basePath);
        JLabel label = new JLabel("New Game");
        Font font = new Font("Arial", Font.BOLD, 70);
        label.setFont(font);
        JButton btn = new JButton();
        btn.add(label);

        setSize(800, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        panel.setLayout(new BorderLayout());

        btn.setPreferredSize(new Dimension(40, 100));
        btn.addActionListener(e -> newGameClicked());

        panel.add(btn, BorderLayout.SOUTH);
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
