package ui;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.io.File;
import java.awt.GridBagConstraints;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

/** Pop-up window when any of the players wins.
 */
public class GameOver extends JFrame {
    public GameOver(String caption) {
        setSize(800, 800);
        setLocationRelativeTo(null);
        JButton closeButton = new JButton("Close");
        JLabel label = new JLabel(caption);

        label.setFont(new Font("Segoe UI", Font.BOLD, 42));
        closeButton.setFont(new Font("Segoe UI", Font.BOLD, 20));
        //Shuts down the project
        closeButton.addActionListener(e -> System.exit(0));

        String basePath = System.getProperty("user.dir") +
                File.separator + "assets" + File.separator + "bg.png";
                
        BackgroundPanel panel = new BackgroundPanel(basePath);
        panel.setLayout(new GridBagLayout());
        panel.add(label);
        panel.add(closeButton);
        //Styling 
        GridBagConstraints constr = new GridBagConstraints();
        constr.gridx = 0;
        constr.gridy = 0;
        constr.anchor = GridBagConstraints.CENTER;
        panel.add(label, constr);
        
        constr.gridy = 1;
        panel.add(closeButton, constr);
        
        add(panel);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
}
