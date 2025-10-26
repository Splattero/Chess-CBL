package ui;

import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import javax.imageio.*;

/** Panel containing the background image on the entry screen.
 */
public class BackgroundPanel extends JPanel {
    private Image image;

    public BackgroundPanel(String path) {
        try {
            //Reads image from path
            image = ImageIO.read(new File(path));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        setPreferredSize(new Dimension(800, 800));
    }

    /** Draws the background image fitting the panel.
     */
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
    }
}