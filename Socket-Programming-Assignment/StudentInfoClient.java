import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class StudentInfoClient {
    private static final String HOST = "127.0.0.1";
    private static final int PORT = 5000;

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PORT);
                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
                Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to server: " + HOST + ":" + PORT);
            System.out.print("Enter number of students: ");
            int total = Integer.parseInt(scanner.nextLine().trim());

            for (int i = 1; i <= total; i++) {
                System.out.println("\nStudent " + i + ":");

                System.out.print("Enter Student Full ID: ");
                int id = Integer.parseInt(scanner.nextLine().trim());

                System.out.print("Enter Student Full Name: ");
                String name = scanner.nextLine().trim();

                System.out.print("Enter Student  Marks: ");
                int marks = Integer.parseInt(scanner.nextLine().trim());

                writer.println(id + "," + name + "," + marks);
            }

            writer.println("END");
            System.out.println("\nAll students information sent successfully.");

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input type. Please enter numeric values for ID and Marks.");
        }
    }
}
