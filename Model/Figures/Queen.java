package Model.Figures;

import javax.swing.ImageIcon;
import Model.Position;
import Game.Player;

public class Queen extends AbstractFigure {

    public Queen(Color color, Position position, ImageIcon icon) {
        super(color, "Queen", position, icon);
    }
    
    @Override
    public boolean isMoveValid(Position target, AbstractFigure[][] figures, Player playerInTurn) {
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
                    changePlayer(playerInTurn);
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
                    changePlayer(playerInTurn);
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
                    changePlayer(playerInTurn);
                    return true;
                }
            }
            // Occupied by friendly
            else {
                return false;
            }
        }
        
        return false;
    }
}
