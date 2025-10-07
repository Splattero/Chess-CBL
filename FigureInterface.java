public abstract class FigureInterface {
    public int xCoordinate;
    public int yCoordinate;

    public FigureInterface(int yCor, int xCor) {
        this.xCoordinate = xCor;
        this.yCoordinate = yCor;
    }

    public void move(int yCor, int xCor) {
    }
}
