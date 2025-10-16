package Model.Figures;
import javax.swing.ImageIcon;
import Model.Position;

public abstract class AbstractFigure {

    public enum Color {
        WHITE,
        BLACK
    }

    final Color color;
    final String type;
    public Position position;
    final ImageIcon originalIcon;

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
    
    public abstract boolean isMoveValid(Position target, AbstractFigure[][] board);
}
