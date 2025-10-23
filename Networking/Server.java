package Networking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class Server {
    private int port;

    public Server(int port) {
        this.port = port;
    }

    public void start() throws IOException{
        ServerSocket serverSocket = new ServerSocket(port);
        Socket socketWhite = serverSocket.accept();
        System.out.println("Player 1 joined");
        Socket socketBlack = serverSocket.accept();
        System.out.println("Player 2 joined");

        BufferedReader inWhite = new BufferedReader(new InputStreamReader(socketWhite.getInputStream()));
        PrintWriter outWhite = new PrintWriter(socketWhite.getOutputStream(), true);

        BufferedReader inBlack = new BufferedReader(new InputStreamReader(socketBlack.getInputStream()));
        PrintWriter outBlack = new PrintWriter(socketBlack.getOutputStream(), true);

        new Thread(() -> {
            try{
                String message1;
                while((message1 = inWhite.readLine()) != null) {
                    System.out.println(message1);
                    outBlack.println(message1);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
        
        new Thread(()-> {
            try{
                String message2;
                while((message2 = inBlack.readLine()) != null){
                    System.out.println(message2);
                    outWhite.println(message2);
                }
            } catch (IOException e){
                e.printStackTrace();
            }
        }).start();
    }
}
