import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try {
            // ===============================
            // 1. File Create
            // ===============================
            // এখানে students.txt নামে একটি file তৈরি হবে

            File myFile = new File("students.txt");

            if (myFile.createNewFile()) {
                System.out.println("File created: " + myFile.getName());
            } else {
                System.out.println("File already exists.");
            }


            // ===============================
            // 2. Write Data into File
            // ===============================
            // FileWriter দিয়ে file-এর ভিতরে data লেখা হয়

            FileWriter writer = new FileWriter("students.txt");

            writer.write("Student Name: Rahim\n");
            writer.write("Student ID: 101\n");
            writer.write("Department: CSE\n");

            writer.close();

            System.out.println("Data written successfully.");


            // ===============================
            // 3. Read Data from File
            // ===============================
            // Scanner দিয়ে file থেকে data পড়া হচ্ছে

            File readFile = new File("students.txt");
            Scanner reader = new Scanner(readFile);

            System.out.println("\n===== File Data =====");

            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }

            reader.close();


            // ===============================
            // 4. File Information
            // ===============================

            System.out.println("\n===== File Information =====");
            System.out.println("File Name: " + myFile.getName());
            System.out.println("File Path: " + myFile.getAbsolutePath());
            System.out.println("File Size: " + myFile.length() + " bytes");
            System.out.println("Can Write: " + myFile.canWrite());
            System.out.println("Can Read: " + myFile.canRead());


            // ===============================
            // 5. Delete File
            // ===============================
            // নিচের code uncomment করলে file delete হয়ে যাবে

            /*
            if (myFile.delete()) {
                System.out.println("File deleted: " + myFile.getName());
            } else {
                System.out.println("Failed to delete file.");
            }
            */

        } catch (Exception e) {
            System.out.println("An error occurred.");
            System.out.println(e.getMessage());
        }
    }
}