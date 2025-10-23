package Game;

import Model.*;
import Model.Figures.AbstractFigure;
import ui.ChessBoardPanel;
import Model.Figures.King;

public class Controller {

    private FiguresInit figures;
    private ChessBoardPanel boardButtons;
    private Position selected;
    public Player playerInTurn = new Player(Player.Color.WHITE);

    public Controller(FiguresInit model) {
        this.figures = model;
    }

    public void setBoard(ChessBoardPanel boardButtons) {
        this.boardButtons = boardButtons;
        refreshBoardIcons();
    }

    public void onSquareClicked(int x, int y) {
        Position clickedPos = new Position(x, y);
        AbstractFigure piece = figures.getPiece(clickedPos);

        if (selected == null) {
            if (piece != null) {
                selected = clickedPos;
            }
        } else {
            AbstractFigure moving = figures.getPiece(selected);
            if (String.valueOf(moving.getColor()).equals(String.valueOf(playerInTurn.color))) {
                if (moving != null
                    && moving.isMoveValid(clickedPos, figures.getBoard())) {
                    changePlayer(playerInTurn);
                    figures.movePiece(selected, clickedPos);

                    // Looking for white checkmate
                    Position whiteKingPos = King.find(figures.getBoard(), AbstractFigure.Color.WHITE);
                    if (whiteKingPos == null) {
                        System.out.println("Game over: Black Wins");
                    }
                    else {
                        King whiteKing = (King)figures.getBoard()[whiteKingPos.getY()][whiteKingPos.getX()];
                        if (whiteKing.checkmate(figures.getBoard(), 0)) {
                            System.out.println("CHECKMATE WHITE");
                            
                        }
                    }

                    // Looking for black checkmate
                    Position blackKingPos = King.find(figures.getBoard(), AbstractFigure.Color.BLACK);
                    if (blackKingPos == null) {
                        System.out.println("Game over: White Wins");
                    }
                    else {
                        King blackKing = (King)figures.getBoard()[blackKingPos.getY()][blackKingPos.getX()];
                        if (blackKing.checkmate(figures.getBoard(), 0)) {
                            System.out.println("CHECKMATE BLACK");
                        }
                    }
                }
            }
            selected = null;
            refreshBoardIcons();
        }
    }

    private void refreshBoardIcons() {
        AbstractFigure[][] fig = figures.getBoard();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (fig[i][j] != null) {
                    boardButtons.setIcon(j, i, fig[i][j].getIcon());
                } else {
                    boardButtons.clearIcon(j, i);
                }
            }
        }
    }

    protected void changePlayer(Player playerInTurn) {
        if (String.valueOf(playerInTurn.color).equals("WHITE")) {
            playerInTurn.setPlayerColor(Player.Color.BLACK);
        } else {
            playerInTurn.setPlayerColor(Player.Color.WHITE);
        }
    }
}
