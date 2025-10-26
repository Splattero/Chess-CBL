package Networking;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import Model.Position;
import Game.Controller;

/** Network client that connects to a server to establish the multiplayer game.
 */
public class Client {
    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;
    private Controller controller;

    /**
     * Constructor of the client class.
     * @param host Host's IP address.
     * @param port Port.
     * @param controller Applied game logic.
     * @throws IOException If IO exception could be thrown when creating a socket.
     */
    public Client(String host, int port, Controller controller) throws IOException {
        this.socket = new Socket(host, port);
        this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.writer = new PrintWriter(socket.getOutputStream(), true);
        this.controller = controller;
    }

    public void sendMove(Position start, Position move) {
        writer.println(start.translateToString() + " " + move.translateToString());
    }

    /** Continuously listens for data sent from the server.
     * Receives coordinates in string format which are then passed to the client's controller,
     * so his board is updated and then switches turns.
     */
    public void listen() {
        new Thread(() -> {
            try {
                String response;
                while ((response = reader.readLine()) != null) {
                    String[] moveCor = response.split(" ");
                    int startX = Integer.parseInt(moveCor[0]);
                    int startY = Integer.parseInt(moveCor[1]);
                    int endX = Integer.parseInt(moveCor[2]);
                    int endY = Integer.parseInt(moveCor[3]);
                    controller.received(new Position(startX, startY), new Position(endX, endY));
                    controller.changePlayer(controller.playerInTurn);

                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
