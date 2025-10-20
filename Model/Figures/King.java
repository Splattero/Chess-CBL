package Model.Figures;

import javax.swing.ImageIcon;

import Model.Position;
import Game.Player;

public class King extends AbstractFigure {

    public King(Color color, Position position, ImageIcon icon) {
        super(color, "King", position, icon);
    }
    
    @Override
    public boolean isMoveValid(Position target, AbstractFigure[][] figures, Player playerInTurn) {
        int xMove = target.getX() - position.getX();
        int yMove = target.getY() - position.getY();

        // Checking if valid distance moved and for null movement (0 change)
        if (Math.abs(xMove) <= 1 && Math.abs(yMove) <= 1 && !(xMove == 0 && yMove == 0)) {
            boolean occupied = (figures[target.getY()][target.getX()] != null);
            if (occupied) {
                // Return valid move if occupied by enemy, else occupied by friendly and not valid
                if (figures[target.getY()][target.getX()].color != color) {
                    changePlayer(playerInTurn);
                    return true;
                } else {
                    return false;
                }
            }
            else {
                changePlayer(playerInTurn);
                return true;
            }
        }

        return false;
    }
}
