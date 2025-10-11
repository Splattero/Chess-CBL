import java.awt.Color;

import javax.swing.JButton;

public class ChessSquare {
    public static final Color BG_COLOR = Color.LIGHT_GRAY;
    public static final Color HEADER_COLOR = Color.ORANGE;    //Color for coordinate squares
    public static final Color COLOR_T1 = new Color(1.0f, 1.0f, 1.0f);   //Primary (Type 1) color
    public static final Color COLOR_T2 = new Color(0.0f, 0.0f, 0.0f);   //Secondary (Type 2) color

    JButton button;
    String squareID;
    Color color;
    Position position;
    int figureId = -1;

    ChessSquare(int xPos, int yPos, Color squareColor, int figureID) {
        position = new Position(xPos, yPos);
        squareID = position.translateToString();
        color = squareColor;
        figureId = figureID;

        button = new JButton(squareID);
        button.setBackground(color);
    }
}

