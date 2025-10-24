package ui;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class GameOver extends JFrame {
    public GameOver(String caption) {
        setSize(800, 800);
        JButton closeButton = new JButton("Close");
        JLabel label = new JLabel(caption);
        label.setFont(new Font("Segoe UI", Font.BOLD, 42));
        closeButton.addActionListener(e -> System.exit(0));
        String basePath = System.getProperty("user.dir") +
                File.separator + "assets" + File.separator + "bg.png";
        BackgroundPanel panel = new BackgroundPanel(basePath);
        panel.setLayout(new GridBagLayout());
        closeButton.setFont(new Font("Segoe UI", Font.BOLD, 20));
        panel.add(label);
        panel.add(closeButton);
        add(panel);
        setResizable(false);
        setVisible(true);
    }
}
