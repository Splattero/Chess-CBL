package Model.Figures;

import javax.swing.ImageIcon;

import Model.Position;
import Game.Player;

public class Castle extends AbstractFigure {


    public Castle(Color color, Position position, ImageIcon icon) {
        super(color, "Castle", position, icon);
    }
    
    @Override
    public boolean isMoveValid(Position target, AbstractFigure[][] figures, Player playerInTurn) {

        int xCurrent = position.getX();
        int yCurrent = position.getY();

        int targetX = target.getX();
        int targetY = target.getY();

        int xDirection;
        if (target.getX() > xCurrent) {
            xDirection = 1;
        } else if (target.getX() < xCurrent) {
            xDirection = -1;
        } else {
            xDirection = 0;
        }

        int yDirection;
        if (target.getY() > yCurrent) {
            yDirection = 1;
        } else if (target.getY() < yCurrent) {
            yDirection = -1;
        } else {
            yDirection = 0;
        }
        
        int nextX = xCurrent + xDirection;
        int nextY = yCurrent + yDirection;
        
        if (targetX == xCurrent && targetY == yCurrent) {
            return false;
        }
        if (figures[targetY][targetX] != null
            && figures[targetY][targetX].color == figures[yCurrent][xCurrent].color) { 
            return false;
        }

        if (targetX - xCurrent != 0 && targetY - yCurrent == 0) {
            while (nextX != targetX) {
                if (figures[yCurrent][nextX] != null) {
                    return false;
                }
                nextX += xDirection;
            }
        } else if (targetY - yCurrent != 0 && targetX - xCurrent == 0) {
            while (nextY != targetY) {
                if (figures[nextY][xCurrent] != null) {
                    return false;
                }
                nextY += yDirection;
            }
        } else {
            return false;
        }
        changePlayer(playerInTurn);
        return true;
        

    }
}
