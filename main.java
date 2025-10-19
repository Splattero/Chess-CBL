import Game.Controller;
import Model.FiguresInit;
import ui.ChessBoardPanel;
import ui.ChessFrame;

public class main {
    public static void main(String[] args) {
        FiguresInit figures = new FiguresInit();
        Controller controller = new Controller(figures);
        ChessBoardPanel boardButtons = new ChessBoardPanel(controller);
        controller.setBoard(boardButtons);
        new ChessFrame(controller, boardButtons);
    }
}