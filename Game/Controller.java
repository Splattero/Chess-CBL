package Game;

import java.io.IOException;
import javax.swing.SwingUtilities;
import Model.*;
import Model.Figures.AbstractFigure;
import Model.Figures.King;
import ui.ChessBoardPanel;
import ui.GameOver;
import Networking.Client;
import java.net.UnknownHostException;

/** Connects the UI with the logic behind the game.
 */
public class Controller {
    private FiguresInit figures;
    private ChessBoardPanel boardButtons;
    private Position selected;
    public Player playerInTurn = new Player(Player.Color.WHITE);
    private Player colorOfPlayer;
    private Client client = null;
    private boolean isHost;
    private boolean gameOver = false;

    public Position startPos;

    /**Constructor of the Controller without networking.
     * @param model Figures on the board.
     */
    public Controller(FiguresInit model) {
        this.figures = model;
        this.colorOfPlayer = null;
    }

    /**Constructor of the Controller with networking.
     * @param model Figures on the board.
     */
    public Controller(FiguresInit model, String ipAddress, boolean isHost) throws IOException {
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
    
    /** Processes new moves received from another the server.
     * @param start Position before the move.
     * @param end Position after the move.
     */
    public void received(Position start, Position end) {
        SwingUtilities.invokeLater(() -> {
            figures.movePiece(start, end);
            refreshBoardIcons();
        });
    }

    /**Sets the buttons on the board and refreshes the icons.
     * @param boardButtons buttons on the board.
     */
    public void setBoard(ChessBoardPanel boardButtons) {
        this.boardButtons = boardButtons;
        refreshBoardIcons();
    }

    /**The logic on click of a square.
     * @param x x coordinate of the clicked button.
     * @param y y coordinate of the clicked button.
     */
    public void onSquareClicked(int x, int y) {
        if ((this.colorOfPlayer == null
            || String.valueOf(this.colorOfPlayer.color).equals(String.valueOf(playerInTurn.color)))
            && !gameOver) {
            Position clickedPos = new Position(x, y);
            AbstractFigure piece = figures.getPiece(clickedPos);

            // Checking if already selected a square
            if (selected == null) {
                /*
                If so and there exists a figure on square,
                         then set the starting position to the selected square
                 */
                if (piece != null) {
                    selected = clickedPos;
                    startPos = clickedPos;
                }
            } else {
                AbstractFigure moving = figures.getPiece(selected);
                // Checks for valid selection (Same color figure as players team color)
                if (String.valueOf(moving.getColor()).equals(String.valueOf(playerInTurn.color))) {
                    // Checks if move is legal
                    if (moving.isMoveValid(clickedPos, figures.getBoard())) {

                        // If playing on local network then send move to server
                        if (client != null) {
                            client.sendMove(startPos, clickedPos);
                        }
                        // Move figure
                        figures.movePiece(selected, clickedPos);

                        // Change the active player in turn
                        changePlayer(playerInTurn);
                        
                        // Looking for white checkmate
                        Position whiteKingPos 
                            = King.find(figures.getBoard(), AbstractFigure.Color.WHITE);
                        if (whiteKingPos == null) {
                            new GameOver("Game over: Black Wins");
                            gameOver = true;
                            boardButtons.hideFrame();
                            
                        } else {
                            King whiteKing 
                                = (King)figures.getBoard()[whiteKingPos.getY()][whiteKingPos.getX()];
                            if (whiteKing.checkmate(figures.getBoard(), 0)) {
                                new GameOver("CHECKMATE WHITE");
                                gameOver = true;
                                boardButtons.hideFrame();
                            }
                        }

                        // Looking for black checkmate
                        Position blackKingPos 
                            = King.find(figures.getBoard(), AbstractFigure.Color.BLACK);
                        if (blackKingPos == null) {
                            new GameOver("Game over: White Wins");
                            gameOver = true;
                            boardButtons.hideFrame();
                        }
                        else {
                            King blackKing 
                                = (King)figures.getBoard()[blackKingPos.getY()][blackKingPos.getX()];
                            if (blackKing.checkmate(figures.getBoard(), 0)) {
                                new GameOver("CHECKMATE BLACK");
                                gameOver = true;
                                boardButtons.hideFrame();
                            }
                        }
                    }
                }

                // Deselect figure and refresh board icons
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

    /** Changes the player in turn.
     * @param playerInTurn keeps track of the player in turn.
     */
    public void changePlayer(Player playerInTurn) {
        if (String.valueOf(playerInTurn.color).equals("WHITE")) {
            playerInTurn.setPlayerColor(Player.Color.BLACK);
        } else {
            playerInTurn.setPlayerColor(Player.Color.WHITE);
        }
    }
}
