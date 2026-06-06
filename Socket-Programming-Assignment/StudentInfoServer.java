import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;

public class StudentInfoServer {
    private static final int PORT = 5000;
    private static final int MAX_STUDENTS = 100;

    public static void main(String[] args) {
        HashMap<Integer, Integer[]> studentMarksMap = new HashMap<>();
        String[] studentNames = new String[MAX_STUDENTS];
        ArrayList<Integer> idOrder = new ArrayList<>();
        int studentCount = 0;

        System.out.println("Server started on port " + PORT + ". Waiting for client...");

        try (ServerSocket serverSocket = new ServerSocket(PORT);
                Socket socket = serverSocket.accept();
                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Client connected: " + socket.getInetAddress().getHostAddress());
            String line;

            while ((line = reader.readLine()) != null) {
                if ("END".equalsIgnoreCase(line.trim())) {
                    break;
                }

                String[] parts = line.split(",", 3);
                if (parts.length != 3) {
                    System.out.println("Invalid data skipped: " + line);
                    continue;
                }

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    int marks = Integer.parseInt(parts[2].trim());

                    studentMarksMap.put(id, new Integer[] { marks });

                    if (!idOrder.contains(id)) {
                        idOrder.add(id);
                    }

                    boolean existingNameUpdated = false;
                    for (int i = 0; i < studentCount; i++) {
                        int existingId = idOrder.get(i);
                        if (existingId == id) {
                            studentNames[i] = name;
                            existingNameUpdated = true;
                            break;
                        }
                    }

                    if (!existingNameUpdated && studentCount < MAX_STUDENTS) {
                        studentNames[studentCount] = name;
                        studentCount++;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number format skipped: " + line);
                }
            }

            System.out.println("\nAll received student records:");
            System.out.println("ID\tName\tMarks");

            for (int i = 0; i < studentCount; i++) {
                int id = idOrder.get(i);
                Integer[] marksArray = studentMarksMap.get(id);
                int marks = (marksArray != null && marksArray.length > 0) ? marksArray[0] : -1;
                System.out.println(id + "\t" + studentNames[i] + "\t" + marks);
            }

            System.out.println("\nTotal students received: " + studentCount);

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
