package Game;

public class Player {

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
