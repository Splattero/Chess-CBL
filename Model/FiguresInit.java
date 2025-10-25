package Model;
import Model.Figures.*;
import java.awt.Image;
import java.io.File;
import javax.swing.ImageIcon;

/** 
 * Initializes the start set of figures for a chess game, along with their coordinates and icons.
 */
public class FiguresInit {

    // Array of all figures (Array index linked to position of the figure on the grid)
    private AbstractFigure[][] figures = new AbstractFigure[8][8];

    // Array of classes used to specify order needed for initialization of figures on chess board
    private static final Class[] FIGUREORDER = {
        Castle.class, Knight.class, Bishop.class, Queen.class,
        King.class, Bishop.class, Knight.class, Castle.class
    };


    public FiguresInit() {
        initPieces();
    }

    public AbstractFigure getPiece(Position pos) {
        return figures[pos.getY()][pos.getX()];
    }

    public AbstractFigure[][] getBoard() {
        return figures;
    }


    /**
    * @param current position of figure to be moved
    * @param target position of where to move it
    * Method to move a figure from one square to another.
    * Sets the position of the figure as the target position.
    */
    public void movePiece(Position current, Position target) {
        AbstractFigure fig = figures[current.getY()][current.getX()];
        figures[current.getY()][current.getX()] = null;
        figures[target.getY()][target.getX()] = fig;
        fig.setPosition(target);
    }


    /**
     * Method responsible for populating figures array with figure objects.
     * Called upon construction of FiguresInit object.
     */
    public void initPieces() {
        for (int i = 0; i < 8; i++) {
            Class pieceClass = FIGUREORDER[i];
            try {
                //Creates objects in order specified in FIGUREORDER class array.
                AbstractFigure figure = (AbstractFigure) pieceClass.getConstructor(
                        AbstractFigure.Color.class, Position.class, ImageIcon.class).newInstance(
                                AbstractFigure.Color.WHITE,
                                new Position(i, 0),
                                loadIcon(getIconName(pieceClass, AbstractFigure.Color.WHITE)));
                figures[0][i] = figure;
            } catch (Exception e) {
                continue;
            }
        }

        
        for (int i = 0; i < 8; i++) {
            figures[1][i] = new Pawn(
                    AbstractFigure.Color.WHITE,
                    new Position(i, 1),
                    loadIcon("whitepawn.png"));
        }

        for (int i = 0; i < 8; i++) {
            figures[6][i] = new Pawn( 
                    AbstractFigure.Color.BLACK,
                    new Position(i, 6),
                    loadIcon("blackpawn.png"));
        }

        for (int i = 0; i < 8; i++) {
            Class pieceClass = FIGUREORDER[i];
            try {
                AbstractFigure figure = (AbstractFigure) pieceClass.getConstructor(
                        AbstractFigure.Color.class, Position.class,ImageIcon.class).newInstance(
                                AbstractFigure.Color.BLACK,
                                new Position(i, 7),
                                loadIcon(getIconName(pieceClass, AbstractFigure.Color.BLACK)));
                figures[7][i] = figure;
            } catch (Exception e) {
                continue;
            }
        }
    }


    private String getIconName(Class c, AbstractFigure.Color color) {
        if (color == AbstractFigure.Color.WHITE) {
            if (c == Castle.class) {
                return "whiteCastle.png";
            }
            if (c == Knight.class) {
                return "whiteKnight.png";
            }
            if (c == Bishop.class) {
                return "whiteBishop.png";
            }
            if (c == Queen.class) {
                return "whiteQueen.png";
            }
            if (c == King.class) {
                return "whiteKing.png";
            }
        } else {
            if (c == Castle.class) {
                return "blackCastle.png";
            }
            if (c == Knight.class) {
                return "blackKnight.png";
            }
            if (c == Bishop.class) {
                return "blackbishop.png";
            }
            if (c == Queen.class) {
                return "blackQueen.png";
            }
            if (c == King.class) {
                return "blackKing.png";
            }
        }
        return "";
    }


    /**Returns the icon for the specific figure.
     * @param name the color and the name of the piece concatinated.
     * @return returns the resized version of the found icon.
     */
    public ImageIcon loadIcon(String name) {
        String basePath = System.getProperty("user.dir")
            + File.separator + "assets" + File.separator + name;
        return resizeIcon(new ImageIcon(basePath));
    }

    private static ImageIcon resizeIcon(ImageIcon originalIcon) {
        if (originalIcon == null) {
            return null;
        }

        Image originalImage = originalIcon.getImage();
        Image scaledImage = originalImage.getScaledInstance(
                50,
                50,
                Image.SCALE_SMOOTH);

        return new ImageIcon(scaledImage);
    }
    

    /**
     * Custom static method used to deep clone the 8x8 array of figures representing the state of the board. Necessary for the 
     * checkmate method in King.java for simulating potential positions of the king (otherwise would modify actual board 
     * because of references to original array).
     * 
     * @param original 8x8 Array representing state of board to be cloned
     * 
     * @return A deserialized / dereferenced copy of the board array
     */
    public static final AbstractFigure[][] cloneBoard(AbstractFigure[][] original) {
        // Initializing copy array
        AbstractFigure boardCopy[][] = new AbstractFigure[original.length][original[0].length];

        for (int i = 0; i < original.length; i++) {
            for (int j = 0; j < original[i].length; j++) {

                // Getting object from board
                AbstractFigure chosen = original[i][j];

                if (chosen != null) {
                    // Getting class of object (Pawn, King, etc) for constructor
                    Class figClass = chosen.getClass();

                    // Making deserialized copy of object
                    try {
                        AbstractFigure figCopy = 
                        (AbstractFigure) figClass.getConstructor
                        (AbstractFigure.Color.class, Position.class, ImageIcon.class).newInstance(
                            chosen.getColor(),
                            new Position(j, i),
                            chosen.getIcon()
                        );

                        
                        // Putting copy of object into appropriate position in copy of board array
                        boardCopy[i][j] = figCopy;
                    } catch (Exception e) {
                        // In case of exception continue
                        continue;
                    }
                }
            }
        }

        // Returning copy of the board array
        return boardCopy;
    }
}
