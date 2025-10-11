public class Horse extends FigureInterface {

    public Horse(int xCor, int yCor) {
        super(xCor, yCor);
    }
    @Override
    public void move(int yCor, int xCor) {
        this.xCoordinate = xCor + 1;
        this.yCoordinate = yCor + 1;
    }
}
