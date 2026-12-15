import java.io.*;
import java.net.*;
import java.util.concurrent.*;

public class ChatServer {

    // Server port number
    private static final int PORT = 5000;

    // Stores all connected clients
    private static CopyOnWriteArrayList<ClientHandler> clients =
            new CopyOnWriteArrayList<>();

    public static void main(String[] args) {

        System.out.println("Chat server is starting...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Server started on port " + PORT);
            System.out.println("Waiting for clients...");

            while (true) {

                // Accept a new client connection
                Socket socket = serverSocket.accept();

                System.out.println("New client connected!");

                // Create a separate thread for each client
                ClientHandler handler = new ClientHandler(socket, clients);

                clients.add(handler);

                Thread thread = new Thread(handler);
                thread.start();
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}