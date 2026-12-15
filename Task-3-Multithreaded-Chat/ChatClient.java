import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClient {

    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) {

        try {
            Socket socket = new Socket(HOST, PORT);

            System.out.println("Connected to chat server!");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            Scanner scanner = new Scanner(System.in);

            // Enter username
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            out.println(name);

            // Thread to receive messages
            Thread receiveThread = new Thread(() -> {
                try {
                    String message;

                    while ((message = in.readLine()) != null) {
                        System.out.println("\n" + message);
                    }

                } catch (IOException e) {
                    System.out.println("Disconnected from server.");
                }
            });

            receiveThread.start();

            // Send messages
            System.out.println("Start chatting! Type /exit to leave.");

            while (true) {
                String message = scanner.nextLine();

                if (message.equalsIgnoreCase("/exit")) {
                    break;
                }

                out.println(message);
            }

            socket.close();
            scanner.close();

            System.out.println("You left the chat.");

        } catch (IOException e) {
            System.out.println("Unable to connect to server.");
            System.out.println("Make sure the server is running.");
        }
    }
}