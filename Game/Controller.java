package Game;

import java.io.IOException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import Model.*;
import Model.Figures.AbstractFigure;
import ui.ChessBoardPanel;
import Networking.Client;
import java.net.UnknownHostException;

public class Controller {

    private FiguresInit figures;
    private ChessBoardPanel boardButtons;
    private Position selected;
    public Player playerInTurn = new Player(Player.Color.WHITE);
    private Player colorOfPlayer;
    private Client client = null;
    private boolean isHost;

    public Position startPos;

    public Controller(FiguresInit model) {
        this.figures = model;
    }

    public Controller(FiguresInit model,String ipAddress, boolean isHost) throws IOException {
        this.figures = model;
        this.isHost = isHost;
        if (this.isHost) {
            this.colorOfPlayer = new Player(Player.Color.WHITE);
            this.client = new Client("localhost", 5000, this);
            client.listen();
        } else {
            try {
                this.client = new Client(ipAddress, 5000, this);
                this.colorOfPlayer = new Player(Player.Color.BLACK);
                client.listen();
            } catch (UnknownHostException e) {
                System.out.println(e.getMessage());
            }
        }

    }
    
    public void received(Position start, Position end) {
        SwingUtilities.invokeLater(() -> {
            figures.movePiece(start, end);
            refreshBoardIcons();
        });
    }

    public void setBoard(ChessBoardPanel boardButtons) {
        this.boardButtons = boardButtons;
        refreshBoardIcons();
    }

    public void onSquareClicked(int x, int y) {
        if (this.colorOfPlayer == null
                || String.valueOf(this.colorOfPlayer.color).equals(String.valueOf(playerInTurn.color))) {
            Position clickedPos = new Position(x, y);
            AbstractFigure piece = figures.getPiece(clickedPos);

        if (selected == null) {
            if (piece != null) {
                selected = clickedPos;
                startPos = clickedPos;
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
            } else {
                AbstractFigure moving = figures.getPiece(selected);
                if (String.valueOf(moving.getColor()).equals(String.valueOf(playerInTurn.color))) {
                    if (moving != null
                        && moving.isMoveValid(clickedPos, figures.getBoard(), playerInTurn)) {
                        if (client != null) {
                            client.sendMove(startPos, clickedPos);
                        }
                        figures.movePiece(selected, clickedPos);
                        changePlayer(playerInTurn);
                    }
                }
                selected = null;
                refreshBoardIcons();
            }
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

    public void changePlayer(Player playerInTurn) {
        if (String.valueOf(playerInTurn.color).equals("WHITE")) {
            playerInTurn.setPlayerColor(Player.Color.BLACK);
        } else {
            playerInTurn.setPlayerColor(Player.Color.WHITE);
        }
    }
}
