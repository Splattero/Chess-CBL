package ui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import Game.Controller;
import Model.FiguresInit;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.IOException;

/** Rendered when "Join Game" button is clicked on the EntryScreen.
 * Waits for input of the hosts IP to connect you to his game.
 */
public class JoinGame extends JFrame {

    private JTextField enterIp;
    private JButton joinButton;
    private JButton cancelButton;

    public JoinGame() {
        setTitle("Join Chess Game");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Enter IP Address", SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(2, 1));
        enterIp = new JTextField();
        panel.add(enterIp);
        add(panel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        joinButton = new JButton("Join Game");
        cancelButton = new JButton("Cancel");
        buttonPanel.add(joinButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);

        joinButton.addActionListener(e -> onClick());
        //Closes the project
        cancelButton.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void onClick() {
        // Gets the text from the text field and removes spaces (if exist)
        String ip = enterIp.getText().trim();
        new Thread(() -> {
            try {
                FiguresInit figures = new FiguresInit();
                Controller controller = new Controller(figures, ip, false);
                ChessBoardPanel boardButtons = new ChessBoardPanel(controller);
                controller.setBoard(boardButtons);
                new ChessFrame(controller, boardButtons);
                SwingUtilities.invokeLater(this::dispose);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
