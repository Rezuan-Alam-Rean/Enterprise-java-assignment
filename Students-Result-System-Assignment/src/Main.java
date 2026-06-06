
public class Main {
    public static void main(String[] args) {
        StudentService.addStudent(1, "rizu", new Integer[] { 89, 84, 83, 85 });
        StudentService.addStudent(2, "tahsin", new Integer[] { 92, 95, 83, 98 });
        StudentService.addStudent(3, "niloy", new Integer[] { 98, 85, 82, 91 });
        StudentService.addStudent(4, "mahin", new Integer[] { 96, 92, 87, 80 });

        StudentService.insertIntoDB();
        StudentService.showFromDB();
    }
}
