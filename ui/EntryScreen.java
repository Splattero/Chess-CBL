package ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import Networking.Server;

import Game.Controller;
import Model.FiguresInit;

public class EntryScreen extends JFrame {

    Scanner sc = new Scanner(System.in);
        
    public EntryScreen() {
        String basePath = System.getProperty("user.dir") +
                File.separator + "assets" + File.separator + "bg.png";
        BackgroundPanel panel = new BackgroundPanel(basePath);
        JPanel btnPanel = new JPanel();

        Font font = new Font("Arial", Font.BOLD, 70);

        JButton local = new JButton("New Game");
        JButton create = new JButton("Create New Game");
        JButton join = new JButton("Join New Game");
        local.setFont(font);
        create.setFont(font);
        join.setFont(font);

        setSize(800, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        panel.setLayout(new BorderLayout());
        btnPanel.setLayout(new GridLayout(3, 1));

        local.setPreferredSize(new Dimension(40, 80));
        local.addActionListener(e -> newGameClicked());

        create.setPreferredSize(new Dimension(40, 80));
        create.addActionListener(e -> {
            try {
                gameCreated();
            } catch (IOException e1) {
                e1.printStackTrace();
            }
        });

        join.setPreferredSize(new Dimension(40, 80));
        join.addActionListener(e -> {
            try {
                gameJoined();
            } catch (IOException e1) {
                e1.printStackTrace();
            }
        });

        btnPanel.add(local);
        btnPanel.add(create);
        btnPanel.add(join);

        panel.add(btnPanel, BorderLayout.SOUTH);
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

    public void gameCreated() throws IOException {
        new Thread(() -> {
            try {
                new Server(5000).start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        setVisible(false);
        InetAddress IP = InetAddress.getLocalHost();
        String ipAddress = IP.getHostAddress();
        FiguresInit figures = new FiguresInit();
        Controller controller = new Controller(figures, "", true);
        ChessBoardPanel boardButtons = new ChessBoardPanel(controller);
        controller.setBoard(boardButtons);
        new ChessFrame(controller, boardButtons).setTitle("Host :" + ipAddress);
    }

    public void gameJoined() throws IOException {

        setVisible(false);
        new JoinGame();
    }

}
