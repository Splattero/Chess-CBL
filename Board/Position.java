public class Position {
    private int xIndex;
    private int yIndex;

    Position(int x, int y) {
        this.setPos(x, y);
    }
    
    void setPos(int x, int y) {
        xIndex = x;
        yIndex = y;
    }

    int getX() {
        return xIndex;
    }

    int getY() {
        return yIndex;
    }

    String translateToString() {
        String xCoord = String.valueOf((char)(xIndex+65));
        String yCoord = String.valueOf(yIndex + 1);
        return xCoord + yCoord;
    }
}
