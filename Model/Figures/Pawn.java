package Model.Figures;

import javax.swing.ImageIcon;

import Model.Position;

public class Pawn extends AbstractFigure {

    public Pawn(Color color, Position position, ImageIcon icon) {
        super(color, "Pawn", position, icon);
    }
    
    @Override
    public boolean isMoveValid(Position target, AbstractFigure[][] figures) {
        int direction = (color == Color.WHITE) ? 1 : -1;
        int xMove = target.getX() - position.getX();
        int yMove = target.getY() - position.getY();
        if (xMove == 0 && yMove == direction && figures[target.getY()][target.getX()] == null) {
            return true;
        } else if (Math.abs(xMove) == 1 && yMove == direction
                && figures[target.getY()][target.getX()] != null) {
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
