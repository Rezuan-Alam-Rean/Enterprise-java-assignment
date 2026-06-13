import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        try {
            // Client server এর সাথে connect করছে
            // localhost মানে নিজের computer
            // 5000 হলো server port number
            Socket socket = new Socket("localhost", 5000);

            System.out.println("Connected to server!");

            // Server-এ message পাঠানোর জন্য PrintWriter ব্যবহার করা হয়েছে
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

            // Server-এ message পাঠানো হচ্ছে
            writer.println("Hello Server, I am Client!");

            System.out.println("Message sent to server.");

            // connection close করা
            writer.close();
            socket.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}