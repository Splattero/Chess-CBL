public abstract class AbstractFigure {

    public enum Color {
        WHITE,
        BLACK
    }

    final Color color;
    final String type;
    public Position position;
    public int figureId;

    public AbstractFigure(Color color, String type, Position position) {
        this.color = color;
        this.type = type;
        this.position = position;
    }

    public abstract boolean isMoveValid(ChessSquare[][] chessSquares, Position target);

    public abstract void figureMovement(ChessSquare[][] chessSquares, Position target);
}
