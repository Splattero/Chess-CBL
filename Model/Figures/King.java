package Model.Figures;

import java.util.ArrayList;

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
        boolean check = false;

        // If already checked all possibilities and still not safe (recursiveOrder > 8) then will return a chain of trues
        if (recursiveOrder > 8) {
            return true;
        } else {
            // Simulating situation where king moves to another position (starts with current position at order 0).
            System.out.println("Order: " + recursiveOrder);
            Position simulatedPos = getPotentialMove(recursiveOrder);

            // Checking if chosen position exists on the board.
            boolean positionExists = !(simulatedPos.getX() < 0 || simulatedPos.getX() > 7 || simulatedPos.getY() < 0 || simulatedPos.getY() > 7);

            // If king can get to said position then continue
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
                printBoard(copy);

                // Iterating through all figures to see if any are able to move on the king
                for (int i = 0; i < copy.length; i++) {
                    for (int j = 0; j < copy.length; j++) {

                        System.out.println("I: " + i + "   J: " + j);

                        // If so (king in danger) then recursively call function with new king position (potential move)
                        if (copy[i][j] != null && copy[i][j].isMoveValid(simulatedPos, copy)) {

                            if (recursiveOrder == 0) {
                                // If all positions have been exhausted and there exists no safety then check if possible to block
                                if (checkmate(copy, recursiveOrder + 1)) {
                                    return !isBlockPossible(copy);
                                }
                                else {
                                    // If there exists safe position the method returns false
                                    return false;
                                }
                            }
                            // If recursiveOrder != 1 then continue the recursion to check if there exists a safe position
                            else {
                                return checkmate(copy, recursiveOrder + 1);
                            }
                        }
                    }
                }
            } else {
                // If position does not exist or not reachable by king continue to next potential move
                return checkmate(figures, recursiveOrder + 1);
            }
        }

        return false;
    }

    private boolean isBlockPossible(AbstractFigure[][] board) {
        // Make a dynamic array that will house figures that can move on king
        ArrayList<Position> killerPositions = new ArrayList<Position>();
        // For clarity
        Position kingPos = this.position;

        // Populate killers array
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                // If not null and can move on king add to array
                AbstractFigure fig = board[i][j];
                if (fig != null && fig.isMoveValid(kingPos, board)) {
                    // Cannot block knight (automatically return false)
                    if (fig.getClass() == Knight.class) {
                        return false;
                    } 
                    else {
                        System.out.print("Added Killer");
                        killerPositions.add(fig.getPosition());
                    }
                }
            }
        }

        // If the checkmate is blockable then all killers will share one or more square such that placing a figure there
        // will block their move on the king. As such it is only required to look at the space between any single one of
        // the killers and the king.
        Position killerOnePos = killerPositions.get(0);

        int deltaX = kingPos.getX() - killerOnePos.getX();
        int deltaY = kingPos.getY() - killerOnePos.getY();

        // Iterating though all squares between king and killer
        for (int i = 0; i < Math.abs(deltaX); i++) {
            for (int j = 0; j < Math.abs(deltaY); j++) {

                // Determining square between king and killer
                int xCoord = kingPos.getX() - (int)Math.signum(deltaX)*i;
                int yCoord = kingPos.getY() - (int)Math.signum(deltaY)*j;
                Position blockPos = new Position(xCoord, yCoord);

                // Iterating through all figures on board
                for (int k = 0; k < board.length; k++) {
                    for (int l = 0; l < board[k].length; l++) {
                        boolean blocked = false;
                        AbstractFigure fig = board[k][l];

                        // Checking if figure is on the same team and can move to block position
                        if (fig != null && fig.color == this.color && fig.isMoveValid(blockPos, board)) {

                            // Make a copy of the board and on said copy move the teammate to the position (blockPos)
                            AbstractFigure boardCopy[][] = FiguresInit.cloneBoard(board);
                            boardCopy[k][l] = null;
                            boardCopy[blockPos.getY()][blockPos.getX()] = fig;

                            // Checking if check still exists when teammate figure moved into block position
                            if (!canBeHit(boardCopy)) {
                                blocked = true;
                            }
                        }

                        // If succesfully blocked (checkmate returns false) then method returns true
                        if (blocked == true) {
                            return true;
                        }
                    }
                }
            }
        }

        // If cannot find a viable block position then return false
        return false;
    }

    private boolean canBeHit(AbstractFigure[][] board) {
        // For clarity
        Position kingPos = this.position;
        printBoard(board);

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                AbstractFigure fig = board[i][j];
                // If the figure can move on king (must be enemy) then return true
                if (fig != null && fig.isMoveValid(kingPos, board)) {
                    return true;
                }
            }
        }

        // If no one can move on king return false
        return false;
    }

    private void printBoard(AbstractFigure[][] board) {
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
