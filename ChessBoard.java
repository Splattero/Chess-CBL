import java.awt.*;
import javax.swing.*;

public class ChessBoard{
    public static final int WINDOW_SIZE = 800;
    public static final int GRID_SIZE = 600;

    JFrame chessFrame = new JFrame();
    JPanel chessPanel = new JPanel(new GridLayout(9, 9));
    JPanel screenPanel = new JPanel(new GridBagLayout());

    //JButton[][] chessSquares = new JButton[9][9];

    ChessSquare[][] chessSquares = new ChessSquare[8][8];
    ChessSquare[][] headerSquares = new ChessSquare[2][8];
    
    public ChessBoard() {
        initializeUI();
    }

    public void initializeUI() {
        windowInit();
        configureChessPanel();
    }

    //Self explanatory
    public void windowInit() {
        chessFrame.setSize(WINDOW_SIZE, WINDOW_SIZE);
        screenPanel.setSize(WINDOW_SIZE, WINDOW_SIZE);
        chessPanel.setPreferredSize(new Dimension(GRID_SIZE, GRID_SIZE));
        chessPanel.setMaximumSize(new Dimension(GRID_SIZE, GRID_SIZE));
        chessPanel.setMinimumSize(new Dimension(GRID_SIZE, GRID_SIZE));

        screenPanel.add(chessPanel);

        chessFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        chessFrame.setVisible(true);
        chessFrame.add(screenPanel);
    }

    //Convert from index (0-7) value to chess x coordinate (A-H)
    String indexToX(int posX) {
        return String.valueOf((char)(posX+65));
    }

    //Convert from index (0-7) value to chess y coordinate (1-8)
    String indexToY(int posY) {
        return String.valueOf(posY+1);
    }

    //Configures the header squares responsible for letters A to H
    public void configureTopBar() {
        //Add arbitrary square in top right corner
        chessPanel.add(new ChessSquare(null, ChessSquare.BG_COLOR).button);

        //Add row of coordinate squares
        for (int i=0; i<8; i++) {
            headerSquares[0][i] = new ChessSquare(indexToX(i), ChessSquare.HEADER_COLOR);
            chessPanel.add(headerSquares[0][i].button);
        }
    }

    //Adds the squares on the side responsible for numbers 1 to 8
    public void addSideSquare(int index) {
        headerSquares[1][index] = new ChessSquare(indexToY(index), ChessSquare.HEADER_COLOR);
        chessPanel.add(headerSquares[1][index].button);
    }

    //Combines all methods to initialize the entire chess grid in order
    public void configureChessPanel() {
        configureTopBar();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                //When at the start of a new row add coordinate square 1-8
                if (j == 0) {
                    addSideSquare(i);
                }

                String coordinate = indexToX(j) + indexToY(i);
                Color color = ChessSquare.COLOR_T1;
                //Condition for half of squares to be of color type 2
                if ((j+i)%2 == 0) {
                    color = ChessSquare.COLOR_T2;
                }

                chessSquares[i][j] = new ChessSquare(coordinate, color);
                chessPanel.add(chessSquares[i][j].button);
            }
        }
    }


    /*
    public void configureChessPanel() {
        chessSquares[0][0] = new JButton();
        chessSquares[0][0].setBackground(Color.LIGHT_GRAY);
        chessPanel.add(chessSquares[0][0]);

        for (int k = 1; k < 9; k++) {
            chessSquares[0][k] = new JButton(String.valueOf(Character.toChars(64 + k)));
            chessPanel.add(chessSquares[0][k]);
        }

        for (int i = 1; i < 9; i++) {
            for (int j = 1; j < 8; j++) {
                if (j == 0) {
                    chessSquares[i][j] = new JButton(String.valueOf(String.valueOf(i)));
                    chessPanel.add(chessSquares[i][j]);
                }
                chessSquares[i][j] = new JButton();

                if ((i + j - 1) % 2 != 0) {
                    chessSquares[i][j].setBackground(Color.BLACK);
                    chessPanel.add(chessSquares[i][j]);
                } else {
                    chessSquares[i][j].setBackground(Color.WHITE);
                    chessPanel.add(chessSquares[i][j]);
                }
            }
        }
    }
    */
    
}
