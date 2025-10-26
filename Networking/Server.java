package Networking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/** Server to establish the multiplayer game.
 */
public class Server {

    private int port;

    public Server(int port) {
        this.port = port;
    }

    /** Initializes the server and waits for exactly two players.
     * @throws IOException IO exception could be thrown when creating a socket.
     */
    public void start() throws IOException {
        
        //Waits for client connections on the port.
        ServerSocket serverSocket = new ServerSocket(port);

        // Blocks until the clients connect.
        Socket socketWhite = serverSocket.accept();
        Socket socketBlack = serverSocket.accept();

        // To read the received text.
        BufferedReader inWhite 
                = new BufferedReader(new InputStreamReader(socketWhite.getInputStream()));
        // To send the text.
        PrintWriter outWhite 
            = new PrintWriter(socketWhite.getOutputStream(), true);

        BufferedReader inBlack 
                = new BufferedReader(new InputStreamReader(socketBlack.getInputStream()));
            
        PrintWriter outBlack 
            = new PrintWriter(socketBlack.getOutputStream(), true);

        //Handles white's moves and sends them to the black.
        new Thread(() -> {
            try {
                String message1;
                // Sends data until white closes its socket
                while ((message1 = inWhite.readLine()) != null) {
                    outBlack.println(message1);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
        
        //Handles black's moves and sends them to the white.
        new Thread(() -> {
            try {
                String message2;
                // Sends data until black closes its socket
                while ((message2 = inBlack.readLine()) != null) {
                    outWhite.println(message2);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
