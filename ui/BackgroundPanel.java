package ui;

import javax.swing.JPanel;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.*;

public class BackgroundPanel extends JPanel {
    private Image image;

    public BackgroundPanel(String path) {
        try {
            image = ImageIO.read(new File(path));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        setPreferredSize(new Dimension(800, 800));
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
    }
}