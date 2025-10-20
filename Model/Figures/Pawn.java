package Model.Figures;

import javax.swing.ImageIcon;

import Model.Position;

import Game.Controller;

import Game.Player;


public class Pawn extends AbstractFigure {

    // True on first move. Required to modify pawn behaviour and allow double move at the beginning.
    boolean firstMove = true;

    public Pawn(Color color, Position position, ImageIcon icon) {
        super(color, "Pawn", position, icon);
    }

    @Override
    public boolean isMoveValid(Position target, AbstractFigure[][] figures, Player playerInTurn) {

        int xMove = target.getX() - position.getX();
        int yMove = target.getY() - position.getY();

        // Determining direction in accordance to team (Pawns only allowed to move in one direction)
        int direction = (color == AbstractFigure.Color.WHITE) ? 1 : -1;

        // Checking if target cell is occupied. Used later to determine case
        boolean occupied = (figures[target.getY()][target.getX()] != null);

        // Case 1: Move forward 2 steps (only allowed on first move)
        if (yMove == direction * 2 && firstMove
                && xMove == 0 && !occupied
                && figures[position.getY() + direction][position.getX()] == null) {
            changePlayer(playerInTurn);
            firstMove = false;
            return true;
        } else if (yMove == direction) {
            // Case 2: Move forward one step
            if (xMove == 0 && !occupied) {
                firstMove = false;
                changePlayer(playerInTurn);
                return true;
            }
            // Case 3: Move diagonally in presence of enemy figure
            else if ((Math.abs(xMove) == 1)
                    && occupied && figures[target.getY()][target.getX()].color != color) {
                firstMove = false;
                changePlayer(playerInTurn);
                return true;
            }
            return false;
        }
        return false;
    }
}
