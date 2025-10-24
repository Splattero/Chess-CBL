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

    public Color getColor() {
        return color;
    }
    

    public Position getPosition() {
        return position;
    }
    

    public ImageIcon getIcon() {
        return originalIcon;
    }
    

    public String getType() {
        return type;
    }


    public void setPosition(Position newPos) {
        this.position = newPos;
    }


    public abstract boolean isMoveValid(Position target, AbstractFigure[][] board);
}
