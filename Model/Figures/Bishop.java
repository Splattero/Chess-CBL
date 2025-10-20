package Model.Figures;

import javax.swing.ImageIcon;
import Model.Position;
import Game.Player;

public class Bishop extends AbstractFigure {

    public Bishop(Color color, Position position, ImageIcon icon) {
        super(color, "Bishop", position, icon);
    }

    @Override
    public boolean isMoveValid (Position target, AbstractFigure[][] figure, Player playerInTurn) {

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
        if (figure[yTarget][xTarget] != null
            && figure[yTarget][xTarget].color == figure[yCurrent][xCurrent].color) { 
            return false;
        }

        // Checking path for obstacles (If found returns false)
        while (nextX != xTarget && nextY != yTarget) {
            if (figure[nextY][nextX] != null) {
                return false;
            }
            nextX += xDirection;
            nextY += yDirection;
        }
        changePlayer(playerInTurn);
        return true;
        

    }
}
