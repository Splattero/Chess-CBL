package Model.Figures;
import javax.swing.ImageIcon;
import Model.Position;
import Game.Player;

/**
 * Superclass for base properties inherited by every figure class
 * Each figure has seperate movement mechanics hence the need for distinct subclasses
 */
public abstract class AbstractFigure {

    public enum Color {
        WHITE,
        BLACK
    }

    final Color color;
    final String type;
    public Position position;
    final ImageIcon originalIcon;

    /**
     * 
     * @param color Color of the figure (White or Black)
     * @param type Identifies subclass overloading the constructor
     * @param position Initial position of the figure on the chess board (Using internal coordinate system)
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
    

    public void setPosition(Position newPos) {
        this.position = newPos;
    }
    
    public abstract boolean isMoveValid(Position target, AbstractFigure[][] board, Player playerInTurn);

    protected void changePlayer(Player playerInTurn) {
        if (String.valueOf(playerInTurn.color).equals("WHITE")) {
            playerInTurn.setPlayerColor(Player.Color.BLACK);
        } else {
            playerInTurn.setPlayerColor(Player.Color.WHITE);
        }
    }
}
