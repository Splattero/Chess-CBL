package Model;

/**
 * Class for managing the position of figures and squares in game.
 * Instead of having multiple variables each in-game object has one Position property.
 * Facilitates translation from internal to display coordinates.
 * 
 * Internal coordinates: 
 * x = {0...7}
 * y = {0...7}
 * 
 * Display coordinates:
 * x = {1...8}
 * y = {A...H}
 * 
 */


public class Position {
    private int xIndex;
    private int yIndex;

    public Position(int x, int y) {
        this.setPos(x, y);
    }
    
    /**
     * Setter function.
     * @param x The x coordinate to which to be set.
     * @param y The y coordinate to which to be set.
     */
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

    /** Translates position from internal system to chess board coordinates.
     */
    public String translateToString() {
        String xCoord = String.valueOf(xIndex);
        String yCoord = String.valueOf(yIndex);
        return xCoord + " " + yCoord;
    }
}
