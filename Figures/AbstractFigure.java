import javax.swing.ImageIcon;

public abstract class AbstractFigure {

    public enum Color {
        WHITE,
        BLACK
    }

    final Color color;
    final String type;
    public Position position;
    public int figureId;
    final ImageIcon originalIcon;

    public AbstractFigure(Color color, String type, Position position, int figureID, ImageIcon originalIcon) {
        this.color = color;
        this.type = type;
        this.position = position;
        this.figureId = figureID;
        this.originalIcon = originalIcon;
    }

    public abstract boolean isMoveValid(ChessSquare[][] chessSquares, Position target);

    public abstract void figureMovement(ChessSquare[][] chessSquares, Position target);

    public abstract void figureRemoval(ChessSquare[][] chessSquares, Position target);
}
