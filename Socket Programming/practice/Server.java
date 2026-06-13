import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        try {
            // ServerSocket দিয়ে server তৈরি করা হয়
            // 5000 হলো port number
            ServerSocket serverSocket = new ServerSocket(5000);

            System.out.println("Server started...");
            System.out.println("Waiting for client...");

            // Client connect না করা পর্যন্ত server wait করবে
            Socket socket = serverSocket.accept();

            System.out.println("Client connected!");

            // Client থেকে message read করার জন্য BufferedReader ব্যবহার করা হয়েছে
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            // Client এর পাঠানো message read করা হচ্ছে
            String message = reader.readLine();

            System.out.println("Client says: " + message);

            // connection close করা
            reader.close();
            socket.close();
            serverSocket.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}