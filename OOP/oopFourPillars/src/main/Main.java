package main;

import encapsulation.Student;
import inheritance.Dog;
import polymorphism.Shape;
import polymorphism.Circle;
import abstraction.Car;

public class Main {
    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       OOP FOUR PILLARS");
        System.out.println("================================\n");

        // Encapsulation
        System.out.println("1. ENCAPSULATION");
        Student s = new Student("Emon", 23);
        System.out.println("Student Name: " + s.getName());
        System.out.println("Student Age: " + s.getAge());

        System.out.println("\n----------------------------\n");

        // Inheritance
        System.out.println("2. INHERITANCE");
        Dog dog = new Dog();
        dog.sound();

        System.out.println("\n----------------------------\n");

        // Polymorphism
        System.out.println("3. POLYMORPHISM");
        Shape shape = new Circle();
        shape.draw();

        System.out.println("\n----------------------------\n");

        // Abstraction
        System.out.println("4. ABSTRACTION");
        Car car = new Car();
        car.start();

        System.out.println("\n================================");
        System.out.println("Program Finished Successfully");
        System.out.println("================================");
    }
}