// ===============================
// OOP Four Pillars Simple Example
// ===============================


// 1. Abstraction
// Abstract class মানে অসম্পূর্ণ class
// এখানে common জিনিস রাখা হয়, কিন্তু object বানানো যায় না
abstract class Person {

    // 2. Encapsulation
    // private variable সরাসরি বাইরে থেকে access করা যাবে না
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter method
    public String getName() {
        return name;
    }

    // Setter method
    public void setName(String name) {
        this.name = name;
    }

    // Getter method
    public int getAge() {
        return age;
    }

    // Setter method
    public void setAge(int age) {
        this.age = age;
    }

    // Abstract method
    // এই method এর body নাই
    // child class এ গিয়ে এই method এর body লিখতে হবে
    public abstract void showRole();

    // Normal method
    public void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}


// 3. Inheritance
// Student class Person class থেকে properties/method পাবে
class Student extends Person {

    private String studentId;

    public Student(String name, int age, String studentId) {
        super(name, age); // parent class constructor call
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    // 4. Polymorphism
    // Parent class এর abstract method এখানে নিজের মতো করে লেখা হয়েছে
    @Override
    public void showRole() {
        System.out.println("Role: Student");
    }

    public void showStudentDetails() {
        showInfo();
        System.out.println("Student ID: " + studentId);
        showRole();
    }
}


// 3. Inheritance
// Teacher class ও Person class থেকে inherit করছে
class Teacher extends Person {

    private String subject;

    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    // 4. Polymorphism
    // একই showRole method, কিন্তু output আলাদা
    @Override
    public void showRole() {
        System.out.println("Role: Teacher");
    }

    public void showTeacherDetails() {
        showInfo();
        System.out.println("Subject: " + subject);
        showRole();
    }
}


// Main class
public class Main {
    public static void main(String[] args) {

        System.out.println("===== Student Information =====");

        Student student1 = new Student("Rahim", 20, "S101");
        student1.showStudentDetails();

        System.out.println();

        System.out.println("===== Teacher Information =====");

        Teacher teacher1 = new Teacher("Karim Sir", 35, "Java Programming");
        teacher1.showTeacherDetails();

        System.out.println();

        // Polymorphism example
        // Person type variable দিয়ে Student object রাখা হয়েছে
        Person person1 = new Student("Nadia", 19, "S102");

        System.out.println("===== Polymorphism Example =====");
        person1.showInfo();
        person1.showRole();
    }
}