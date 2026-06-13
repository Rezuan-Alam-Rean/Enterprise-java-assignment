import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        // ===============================
        // 1. ArrayList Example
        // ===============================
        // ArrayList ordered data রাখে
        // Duplicate value রাখতে পারে

        ArrayList<String> students = new ArrayList<>();

        students.add("Rahim");
        students.add("Karim");
        students.add("Nadia");
        students.add("Rahim"); // Duplicate allowed

        System.out.println("===== ArrayList Example =====");
        System.out.println("Student List: " + students);

        // specific index থেকে data দেখা
        System.out.println("First Student: " + students.get(0));

        // data remove করা
        students.remove("Karim");

        System.out.println("After Removing Karim: " + students);


        System.out.println();


        // ===============================
        // 2. HashSet Example
        // ===============================
        // HashSet duplicate value রাখে না
        // Same value দিলে একবারই রাখবে

        HashSet<String> courses = new HashSet<>();

        courses.add("Java");
        courses.add("Python");
        courses.add("C++");
        courses.add("Java"); // Duplicate, তাই একবারই show করবে

        System.out.println("===== HashSet Example =====");
        System.out.println("Course List: " + courses);


        System.out.println();


        // ===============================
        // 3. HashMap Example
        // ===============================
        // HashMap key-value pair আকারে data রাখে
        // যেমন: studentId -> studentName

        HashMap<Integer, String> studentMap = new HashMap<>();

        studentMap.put(101, "Rahim");
        studentMap.put(102, "Karim");
        studentMap.put(103, "Nadia");

        System.out.println("===== HashMap Example =====");
        System.out.println("Student Map: " + studentMap);

        // key দিয়ে value বের করা
        System.out.println("Student ID 101: " + studentMap.get(101));

        // data update করা
        studentMap.put(102, "Hasan");

        System.out.println("After Updating ID 102: " + studentMap);

        // data remove করা
        studentMap.remove(103);

        System.out.println("After Removing ID 103: " + studentMap);
    }
}