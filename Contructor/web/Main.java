package Contructor.web;
import Contructor.app.Student;
public class Main {
    public static void main(String[] args) {
        Student student1 = new Student(1, "Alice", 20);
        Student student2 = new Student(2, "Bob", 22);

        System.out.println("Student 1: ID=" + student1.getId() + ", Name=" + student1.getName() + ", Age=" + student1.getAge());
        System.out.println("Student 2: ID=" + student2.getId() + ", Name=" + student2.getName() + ", Age=" + student2.getAge());
    }
}