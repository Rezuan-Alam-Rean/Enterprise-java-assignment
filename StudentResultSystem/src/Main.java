
public class Main {
    public static void main(String[] args) {
        StudentService.addStudent(1, "rizu", new Integer[] { 85, 90, 90, 76 });
        StudentService.addStudent(2, "tahsin", new Integer[] { 67, 93, 87, 76 });
        StudentService.addStudent(3, "niloy", new Integer[] { 84, 74, 78, 98 });
        StudentService.addStudent(4, "mahin", new Integer[] { 66, 78, 78, 24 });

        StudentService.insertIntoDB();
        StudentService.showFromDB();
    }
}
