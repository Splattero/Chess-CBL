import java.awt.Color;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class ChessSquare {
    public static final Color BG_COLOR = Color.LIGHT_GRAY;
    public static final Color HEADER_COLOR = Color.ORANGE;
    public static final Color COLOR_T1 = new Color(1.0f, 1.0f, 1.0f);
    public static final Color COLOR_T2 = new Color(0.0f, 0.0f, 0.0f);
    private static final int ICON_SIZE = 50; 
    private static final int PADDING = 4;

    JButton button;
    String squareID;
    Color color;
    Position position;
    int figureId;
    final ImageIcon originalIcon;

    ChessSquare(int xPos, int yPos, Color squareColor, int figureID,ImageIcon originalIcon) {
        position = new Position(xPos, yPos);
        squareID = position.translateToString();
        color = squareColor;
        figureId = figureID;
        this.originalIcon = originalIcon;

        if (position.getX() == 0 || position.getY() == 0) {
            button = new JButton(squareID);
        } else if (figureId != -1) {
            button = new JButton(resizeIcon(originalIcon, ICON_SIZE - PADDING));
        } else {
            button = new JButton();
        }

        button.setBackground(color);
    }

    private ImageIcon resizeIcon(ImageIcon originalIcon, int size) {
        if (originalIcon == null) {
            return null;
        }

        Image originalImage = originalIcon.getImage();
        Image scaledImage = originalImage.getScaledInstance(
                size,
                size,
                Image.SCALE_SMOOTH);

        return new ImageIcon(scaledImage);
    }
}