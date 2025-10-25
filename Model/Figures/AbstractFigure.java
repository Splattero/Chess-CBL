package Model.Figures;
import javax.swing.ImageIcon;
import Model.Position;

/**Superclass for base properties inherited by every figure class.
 * Each figure has seperate movement mechanics hence the need for distinct subclasses
 */
public abstract class AbstractFigure {
    /** Allows only two possible colors of a player.
    */
    public enum Color {
        WHITE,
        BLACK
    }

    final Color color;
    final String type;
    public Position position;
    final ImageIcon originalIcon;

    /** Abstract class inherited from all the other chess pieces.
     * @param color Color of the figure (White or Black)
     * @param type Identifies subclass overloading the constructor
     * @param position Initial position of the figure on the chess board 
     *      (Using internal coordinate system)
     * @param originalIcon Icon associated with figure (Used for display)
     */
    public AbstractFigure(Color color, String type, Position position, ImageIcon originalIcon) {
        this.color = color;
        this.type = type;
        this.position = position;
        this.originalIcon = originalIcon;
    }


    /**
     * Getter for color property of figure
     * @return Color of the figure (AbstractFigure.Color.WHITE or AbstractFigure.Color.BLACK)
     */
    public Color getColor() {
        return color;
    }
    

    /**
     * Getter for position property of figure
     * @return Position of the figure
     */
    public Position getPosition() {
        return position;
    }
    

    /**
     * Getter for icon property of figure
     * @return ImageIcon of figures icon
     */
    public ImageIcon getIcon() {
        return originalIcon;
    }
    

    /**
     * Getter for type property of figure
     * @return String of figure type ("Pawn", "Bishop", etc)
     */
    public String getType() {
        return type;
    }


    /**
     * Sets the internal position property of a figure
     * @param newPos New position of figure
     */
    public void setPosition(Position newPos) {
        this.position = newPos;
    }


    /**
     * Method that checks whether a given move is valid based on the figure executing the move, their original position,
     * the target position and the state of the board.
     * @param target Position where figure is being moved to
     * @param board Figure array representing the state of the board
     * @return True when move can be made, false otherwise (illegal move)
     */
    public abstract boolean isMoveValid(Position target, AbstractFigure[][] board);
}
