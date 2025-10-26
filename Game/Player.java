package Game;

/** To manage the player's color.
 */
public class Player {

    /**
     * Allows only two possible colors of a player.
     */
    public enum Color {
        WHITE,
        BLACK
    }

    public Color color;

    public Player(Color color) {
        this.color = color;
    }

    public void setPlayerColor(Color color) {
        this.color = color;
    }
    
    public Color getPlayerColor(Color color) {
        return color;
    }
}
