package Model.Figures;

import javax.swing.ImageIcon;

import Model.Position;
import Game.Player;

public class Knight extends AbstractFigure {

    public Knight(Color color, Position position, ImageIcon icon) {
        super(color, "Knight", position, icon);
    }
    
    @Override
    public boolean isMoveValid(Position target, AbstractFigure[][] figures, Player playerInTurn) {
        int xMove = target.getX() - position.getX();
        int yMove = target.getY() - position.getY();
        boolean occupied = (figures[target.getY()][target.getX()] != null);

        // Checks if target is empty or if occupied by enemy
        if (!occupied || (occupied && figures[target.getY()][target.getX()].color != color)) {

            // Checks for L shape move
            if (Math.abs(xMove) + Math.abs(yMove) == 3) {
                changePlayer(playerInTurn);
                return true;
            }
        }

        return false;
    }
}
