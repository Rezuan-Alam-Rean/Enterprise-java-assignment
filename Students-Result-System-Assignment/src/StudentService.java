import java.sql.*;
import java.util.*;

import StudentResultSystem.db.DBConnection;

public class StudentService {
    static String[] names = new String[10];
    static int nameIdx = 0;

    static HashMap<Integer, Integer[]> marksMap = new HashMap<>();

    public static void addStudent(int id, String name, Integer[] marks) {
        names[nameIdx++] = name;
        marksMap.put(id, marks);
    }

    public static int total(Integer[] m) {
        int sum = 0;
        for (int i = 0; i < m.length; i++) {
            sum += m[i];
        }
        return sum;
    }

    public static String grade(int t) {
        if (t >= 80)
            return "A+";
        else if (t >= 75)
            return "A";
        else if (t >= 70)
            return "A-";
        else if (t >= 65)
            return "B+";
        else if (t >= 60)
            return "B";
        else if (t >= 55)
            return "B-";
        else if (t >= 50)
            return "C+";
        else if (t >= 45)
            return "C";
        else if (t >= 33)
            return "D";
        else
            return "F";
    }

    public static void insertIntoDB() {
        try {
            Connection con = DBConnection.getConnection();

            String query = """
                    INSERT INTO students (id, name, mark1, mark2, mark3, mark4, total, grade)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                    """;
            PreparedStatement ps = con.prepareStatement(query);

            for(Map.Entry<Integer, Integer[]> e : marksMap.entrySet()) {
                int id = e.getKey();
                Integer[] m = e.getValue();

                int t = total(m);
                String g = grade(t);

                ps.setInt(1, id);
                ps.setString(2, names[id - 1]);
                ps.setInt(3, m[0]);
                ps.setInt(4, m[1]);
                ps.setInt(5, m[2]);
                ps.setInt(6, m[3]);
                ps.setInt(7, t);
                ps.setString(8, g);

                ps.executeUpdate();
            }
        
            System.out.println("Data inserted successfully!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showFromDB() {
        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            System.out.println("\n===== STUDENT RECORDS =====");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("total") + " | " +
                    rs.getString("grade")
                );
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
