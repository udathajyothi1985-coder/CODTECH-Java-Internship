import java.io.*;
import java.net.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class ClientHandler implements Runnable {

    private Socket socket;
    private CopyOnWriteArrayList<ClientHandler> clients;
    private PrintWriter out;
    private BufferedReader in;
    private String clientName;

    public ClientHandler(Socket socket, CopyOnWriteArrayList<ClientHandler> clients) {
        this.socket = socket;
        this.clients = clients;
    }

    @Override
    public void run() {

        try {
            in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            out = new PrintWriter(socket.getOutputStream(), true);

            // Receive client's name
            
            clientName = in.readLine();

            System.out.println(clientName + " joined the chat.");

            broadcast(clientName + " joined the chat!");

            String message;

            // Receive messages continuously
            while ((message = in.readLine()) != null) {
                System.out.println(clientName + ": " + message);

                broadcast(clientName + ": " + message);
            }

        } catch (IOException e) {
            System.out.println(clientName + " disconnected.");
        } finally {
            try {
                clients.remove(this);
                broadcast(clientName + " left the chat.");
                socket.close();
            } catch (IOException e) {
                System.out.println("Error closing client connection.");
            }
        }
    }

    // Send message to all connected clients
    private void broadcast(String message) {
        for (ClientHandler client : clients) {
            if (client.out != null) {
                client.out.println(message);
            }
        }
    }
}