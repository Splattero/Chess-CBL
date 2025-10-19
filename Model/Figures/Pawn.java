package Model.Figures;

import javax.swing.ImageIcon;

import Model.Position;


public class Pawn extends AbstractFigure {

    // True on first move. Required to modify pawn behaviour and allow double move at the beginning.
    Boolean firstMove = true;

    public Pawn(Color color, Position position, ImageIcon icon) {
        super(color, "Pawn", position, icon);
    }
    
    @Override
    public boolean isMoveValid(Position target, AbstractFigure[][] figures) {
        // Determines allowed distance based on firstMove value
        int distance = (firstMove) ? 2: 1;

        // Pawns only able to move in one direction, hence determining positive / negative (up or down)
        int direction = (color == Color.WHITE) ? distance : -distance;

        // Difference between current and target position
        int xMove = target.getX() - position.getX();
        int yMove = target.getY() - position.getY();

        // Checks whether the change in Y axis is valid (allowing for double or single intial move)
        Boolean yMoveValid = (yMove == direction || yMove == direction*0.5);

        // Case when moving forward and target cell not occupied
        if (xMove == 0 && yMoveValid && figures[target.getY()][target.getX()] == null) {
            firstMove = false;
            return true;
        } else if (Math.abs(xMove) == 1 && yMoveValid && figures[target.getY()][target.getX()] != null) { 
            // If target cell occupied by other team figure then return true (will delete said figure and perform move)
            if (figures[target.getY()][target.getX()].color != color) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }
}
