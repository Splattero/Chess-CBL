import java.awt.*;
import javax.swing.*;

public class ChessBoard{
    public static final int WINDOW_SIZE = 800;
    public static final int GRID_SIZE = 600;

    JFrame chessFrame = new JFrame();
    JPanel chessPanel = new JPanel(new GridLayout(9, 9));
    JPanel screenPanel = new JPanel(new GridBagLayout());

    ChessSquare[][] chessSquares = new ChessSquare[8][8];
    ChessSquare[][] headerSquares = new ChessSquare[2][8];
    AbstractFigure[][] figures = new AbstractFigure[2][16];

    private static final Class[] FIGUREORDER = {
        Castle.class, Knight.class, Bishop.class, Queen.class,
        King.class, Bishop.class, Knight.class, Castle.class
    };
    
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
        return String.valueOf((char) (posX + 65));
    }

    //Convert from index (0-7) value to chess y coordinate (1-8)
    String indexToY(int posY) {
        return String.valueOf(posY + 1);
    }

    //Configures the header squares responsible for letters A to H
    public void configureTopBar() {
        //Add arbitrary square in top right corner
        chessPanel.add(new ChessSquare(-1, -1, ChessSquare.BG_COLOR, -1, null).button);

        //Add row of coordinate squares
        for (int i = 0; i < 8; i++) {
            headerSquares[0][i] = new ChessSquare(i, 0, ChessSquare.HEADER_COLOR, -1, null);
            chessPanel.add(headerSquares[0][i].button);
        }
    }

    //Adds the squares on the side responsible for numbers 1 to 8
    public void addSideSquare(int index) {
        headerSquares[1][index] = new ChessSquare(0, index, ChessSquare.HEADER_COLOR, -1, null);
        chessPanel.add(headerSquares[1][index].button);
    }

    //Combines all methods to initialize the entire chess grid in order
    public void configureChessPanel() {
        initializePiecesOnBoard();
        configureTopBar();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                //When at the start of a new row add coordinate square 1-8
                if (j == 0) {
                    addSideSquare(i);
                }

                Color color = ChessSquare.COLOR_T1;
                //Condition for half of squares to be of color type 2
                if ((j + i) % 2 == 0) {
                    color = ChessSquare.COLOR_T2;
                }

                chessSquares[i][j] = new ChessSquare(
                    j + 1, i + 1, color, getFigureId(j + 1, i + 1), getFigureIcon(j + 1, i + 1));
                chessPanel.add(chessSquares[i][j].button);
            }
        }
    }

    public int getFigureId(int x, int y) {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 16; j++) {
                if (figures[i][j] != null) {
                    if (x == figures[i][j].position.getX() && y == figures[i][j].position.getY()) {
                        return figures[i][j].figureId;
                    }
                }
            }
        }
        return -1;
    }

    public ImageIcon getFigureIcon(int x, int y) {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 16; j++) {
                if (figures[i][j] != null) {
                    if (x == figures[i][j].position.getX() && y == figures[i][j].position.getY()) {
                        return figures[i][j].originalIcon;
                    }
                }
            }
        }
        return null;
    }

    public void initializePiecesOnBoard() {
        for (int i = 0; i < 16; i++) {
            AbstractFigure figure;
            int boardX = (i % 8) + 1;

            if (i < 8) {
                int boardY = 1;
                Class pieceClass = FIGUREORDER[i];
                try {
                    // Use Reflection to create the piece instance cleanly
                    figure = (AbstractFigure) pieceClass.getConstructor(
                        AbstractFigure.Color.class, Position.class, int.class
                    ).newInstance(AbstractFigure.Color.WHITE, new Position(boardX, boardY), i);
                } catch (Exception e) {
                    figure = null;
                }

            } else {
                int boardY = 2;
                figure = new Pawn(AbstractFigure.Color.WHITE, new Position(boardX, boardY), i);
            }
            figures[0][i] = figure;
        }

        for (int i = 0; i < 16; i++) {
            AbstractFigure figure;
            int boardX = (i % 8) + 1;
            int figureId = i + 16;
        
            if (i < 8) {
                int boardY = 8;
                Class pieceClass = FIGUREORDER[i];
                try {
                    figure = (AbstractFigure) pieceClass.getConstructor(
                        AbstractFigure.Color.class, Position.class, int.class
                ).newInstance(AbstractFigure.Color.BLACK, new Position(boardX, boardY), i + 16);
                } catch (Exception e) {
                    figure = null;
                }
            } else {
                int boardY = 7;
                figure = new Pawn(
                    AbstractFigure.Color.BLACK, new Position(boardX, boardY), figureId);
            }
            figures[1][i] = figure;
        }
    }
}
