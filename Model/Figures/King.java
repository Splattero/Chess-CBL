package Model.Figures;

import javax.swing.ImageIcon;
import Model.FiguresInit;
import Model.Position;

public class King extends AbstractFigure {

    public King(Color color, Position position, ImageIcon icon) {
        super(color, "King", position, icon);
    }
    
    @Override
    public boolean isMoveValid(Position target, AbstractFigure[][] figures) {
        int xMove = target.getX() - position.getX();
        int yMove = target.getY() - position.getY();

        // Checking if valid distance moved and for null movement (0 change)
        if (Math.abs(xMove) <= 1 && Math.abs(yMove) <= 1 && !(xMove == 0 && yMove == 0)) {
            boolean occupied = (figures[target.getY()][target.getX()] != null);
            if (occupied) {
                // Return valid move if occupied by enemy, else occupied by friendly and not valid
                if (figures[target.getY()][target.getX()].color != color) {
                    return true;
                } else {
                    return false;
                }
            }
            else {
                return true;
            }
        }

        return false;
    }

    // Function to get all potential moves the king can make around his current position (used for checkmate method)
    public Position getPotentialMove(int order) {
        switch (order) {
            case 0: return position;
            case 1: return new Position(position.getX(), position.getY() - 1);
            case 2: return new Position(position.getX(), position.getY() + 1);
            case 3: return new Position(position.getX() + 1, position.getY());
            case 4: return new Position(position.getX() - 1, position.getY());
            case 5: return new Position(position.getX() + 1, position.getY() + 1);
            case 6: return new Position(position.getX() - 1, position.getY() -1);
            case 7: return new Position(position.getX() + 1, position.getY() - 1);
            case 8: return new Position(position.getX() - 1, position.getY() + 1);
            default: return null;
        }
    }

    public boolean checkmate(AbstractFigure[][] figures, int recursiveOrder) {
        // If already checked all possibilities and still not safe (recursiveOrder > 8) then will return a chain of trues
        if (recursiveOrder > 8) {
            return true;
        } else {
            // Simulating situation where king moves to another position.
            System.out.println("Order: " + recursiveOrder);
            Position simulatedPos = getPotentialMove(recursiveOrder);

            // Checking if chosen position exists on the board.
            boolean positionExists = !(simulatedPos.getX() < 0 || simulatedPos.getX() > 7 || simulatedPos.getY() < 0 || simulatedPos.getY() > 7);

            // If king can make chosen move then continue
            if (positionExists && (isMoveValid(simulatedPos, figures) || simulatedPos == position)) {

                System.out.println("Simulated Position: (" + simulatedPos.getY() + "," + simulatedPos.getX() + ")");

                // Deep clones the board to not modify the actual game board while trying simulated positions
                AbstractFigure[][] copy = FiguresInit.cloneBoard(figures);

                // Deletes king from current position and assigns to simulated one (on copy of board)
                AbstractFigure kingTemp = copy[position.getY()][position.getX()];
                copy[position.getY()][position.getX()] = null;
                copy[simulatedPos.getY()][simulatedPos.getX()] = kingTemp;
                kingTemp.setPosition(simulatedPos);

                // FOR DEBUGGING
                printArray(copy);

                // Iterating through all figures to see if any are able to move on the king
                for (int i = 0; i < copy.length; i++) {
                    for (int j = 0; j < copy.length; j++) {

                        System.out.println("I: " + i + "   J: " + j);

                        // If so (king in danger) then recursively call function with new king position (potential move)
                        if (copy[i][j] != null && copy[i][j].isMoveValid(simulatedPos, copy)) {
                            return checkmate(copy, recursiveOrder + 1);
                        }
                    }
                }
            } else {
                // If potential move not possible move on to next possible move
                return checkmate(figures, recursiveOrder + 1);
            }
        }

        // If no figures can move on king then he is safe (no checkmate)
        return false;
    }

    private void printArray(AbstractFigure[][] board) {
        System.out.println("");
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                char present = (board[i][j] != null) ? '1' : ' ';
                System.out.print("[" + present + "]  ");
            }
            System.out.println("");
        }
    }

    public static final Position find(AbstractFigure[][] figures, AbstractFigure.Color teamColor) {
        Position kingPos = null;

        for (int i = 0; i < figures.length; i++) {
            for (int j = 0; j < figures.length; j++) {
                // Check if there is a figure on the given position (necessary to avoid null pointer exception)
                if (figures[i][j] != null) {
                    // Check if figure is king of given color. If so sets kingPos to position and breaks loop
                    if (figures[i][j].getClass() == King.class && figures[i][j].color == teamColor) {
                        kingPos = new Position(i, j);
                        break;
                    }
                }
            }
        }

        return kingPos;
    }
}
