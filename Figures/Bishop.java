import javax.swing.ImageIcon;

public class Bishop extends AbstractFigure {

    public Bishop(Color color, Position position, int figureId) {
        super(color, "Bishop", position, figureId, new ImageIcon(
                color == AbstractFigure.Color.WHITE
                ? "C:\\Users\\20254227\\OneDrive - TU Eindhoven\\Documents\\GitHub\\Chess-CBL"
                        + "\\assets\\whiteBishop.png" : 
                        "C:\\Users\\20254227\\OneDrive - TU Eindhoven\\Documents\\GitHub\\Chess-CBL"
                        + "\\assets\\blackbishop.png"));
    }

    @Override
    public void figureRemoval(ChessSquare[][] chessSquares, Position target) {
        chessSquares[position.getX()][position.getY()].figureId = -1;
        chessSquares[target.getX()][target.getY()].figureId = this.figureId;
    }

    @Override
    public boolean isMoveValid(ChessSquare[][] chessSquares, Position target) {

        //Current position
        int xCurrent = position.getX();
        int yCurrent = position.getY();

        //Target position
        int xTarget = target.getX();
        int yTarget = target.getY();

        //Movement step depending on the target's position
        int xDirection = (xTarget > xCurrent) ? 1 : -1;
        int yDirection = (yTarget > yCurrent) ? 1 : -1;

        //Position of the next square to be checked
        int nextX = xCurrent + xDirection;
        int nextY = yCurrent + yDirection;

        //Check if the move is diagonal
        if (Math.abs(yTarget - yCurrent) != Math.abs(xTarget - xCurrent)) {
            return false;
        }
        if (xTarget == xCurrent) { 
            return false;
        }

        while (nextX + 1 != xTarget || nextY + 1 != yTarget) {
            if (chessSquares[nextX - 1][nextY - 1].figureId != -1
                    && chessSquares[nextX - 1][nextY - 1].color 
                == chessSquares[xCurrent - 1][yCurrent - 1].color) {
                return false;
            }

            nextX += xDirection;
            nextY += yDirection;
        }

        return true;

    }
    
    @Override
    public void figureMovement(ChessSquare[][] chessSquares, Position target) {
        if (isMoveValid(chessSquares, target)) {
            chessSquares[position.getX()][position.getY()].figureId = -1;
            position.setPos(target.getX(), target.getY());
        }
    }
}
