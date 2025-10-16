package Model;
public class Position {
    private int xIndex;
    private int yIndex;

    public Position(int x, int y) {
        this.setPos(x, y);
    }
    
    public void setPos(int x, int y) {
        xIndex = x;
        yIndex = y;
    }

    public int getX() {
        return xIndex;
    }

    public int getY() {
        return yIndex;
    }

    public String translateToString() {
        String xCoord = String.valueOf((char) (xIndex + 65));
        String yCoord = String.valueOf(yIndex + 1);
        return xCoord + yCoord;
    }
}
