package Model.Figures;

import javax.swing.ImageIcon;

import Model.Position;

public class Castle extends AbstractFigure {


    public Castle(Color color, Position position, ImageIcon icon) {
        super(color, "Castle", position, icon);
    }
    
    @Override
    public boolean isMoveValid(Position target, AbstractFigure[][] figures) {
        int direction = (color == Color.WHITE) ? 1 : -1;
        int xMove = target.getX() - position.getX();
        int yMove = target.getY() - position.getY();
        return xMove == 0 && yMove == direction && figures[target.getY()][target.getX()] == null;
    }

    // @Override
    // public void figureRemoval(ChessSquare[][] chessSquares, Position target) {
    //     chessSquares[position.getX()][position.getY()].figureId = -1;
    //     chessSquares[target.getX()][target.getY()].figureId = this.figureId;
    // }

    // @Override
    // public boolean isMoveValid(ChessSquare[][] chessSquares, Position target) {

    //     //Current position
    //     int xCurrent = position.getX();
    //     int yCurrent = position.getY();

    //     //Target position
    //     int xTarget = target.getX();
    //     int yTarget = target.getY();

    //     //Movement step depending on the target's position
    //     int xDirection = (xTarget > xCurrent) ? 1 : -1;
    //     int yDirection = (yTarget > yCurrent) ? 1 : -1;

    //     //Position of the next square to be checked
    //     int nextX = xCurrent + xDirection;
    //     int nextY = yCurrent + yDirection;

    //     //Check if the move is diagonal
    //     if (Math.abs(yTarget - yCurrent) != Math.abs(xTarget - xCurrent)) {
    //         return false;
    //     }

    //     while (nextX != xTarget || nextY != yTarget) {

    //         if (chessSquares[nextX][nextY].figureId == -1) {
    //             return false;
    //         }

    //         nextX += xDirection;
    //         nextY += yDirection;
    //     }

    //     // Check if the target square has figure and if it has, is the figure of the enemy's color

    //     // if (chessSquares[xTarget][yTarget].figureId != -1
    //     //     && chessSquares[xTarget][yTarget].) {
    //     //     return false;
    //     // }

    //     return true;

    // }
    
    // @Override
    // public void figureMovement(ChessSquare[][] chessSquares, Position target) {
    //     if (isMoveValid(chessSquares, target)) {
    //         chessSquares[position.getX()][position.getY()].figureId = -1;
    //         position.setPos(target.getX(), target.getY());
    //     }
    // }
}
