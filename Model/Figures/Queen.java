package Model.Figures;

import javax.swing.ImageIcon;
import Model.Position;

public class Queen extends AbstractFigure {

    public Queen(Color color, Position position, ImageIcon icon) {
        super(color, "Queen", position, icon);
    }
    
    @Override
    public boolean isMoveValid(Position target, AbstractFigure[][] figures) {
        System.out.println("Checking if move valid");
        int xMove = target.getX() - position.getX();
        int yMove = target.getY() - position.getY();
        boolean nullMove = (xMove == 0 && yMove == 0);
        boolean occupied = (figures[target.getY()][target.getX()] != null);

        // Checking if move is not null (0 change)
        if (!nullMove) {
            // Occupied by enemy
            if (occupied && figures[target.getY()][target.getX()].color != color || !occupied) {

                // Establishing Direction for determining path
                int xDirection;
                int yDirection;

                // Try catch blocks to handle exceptions caused by division by zero
                try {
                    xDirection = xMove / Math.abs(xMove);
                } catch (ArithmeticException e) {
                    xDirection = 0;
                }
                try {   
                    yDirection = yMove / Math.abs(yMove);
                } catch (ArithmeticException e) {
                    yDirection = 0;
                }

                // Case 1: Diagonal Movement
                if (Math.abs(xMove) == Math.abs(yMove)) {
                    // Checking if any obstacles in path
                    for (int i = 1; i < xMove; i++) {
                        AbstractFigure path = figures[position.getY() + (i*yDirection)][position.getX() + (i*xDirection)];
                        if (path != null) {
                            return false;
                        }
                    }

                    // If no obstacles found return true (move is valid)
                    return true;
                }

                // Case 2: Vertical Movement
                else if (xMove == 0) {
                    // Checking for obstacles in path
                    for (int i = 1; i < Math.abs(yMove); i++) {
                        AbstractFigure path = figures[position.getY() + (i*yDirection)][position.getX()];
                        if (path != null) {
                            return false;
                        }
                    }

                    // If not found return true
                    return true;
                }

                // Case 3: Horizontal Movement
                else if (yMove == 0) {
                    // Checking path for obstacles
                    for (int i = 1; i < Math.abs(xMove); i++) {
                        AbstractFigure path = figures[position.getY()][position.getX() + (i*xDirection)];
                        if (path != null) {
                            return false;
                        }
                    }

                    // If no obstacles return true
                    return true;
                }
            }
            // Occupied by friendly
            else {
                System.out.println("Occupied by friendly");
                return false;
            }
        }
        
        return false;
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
