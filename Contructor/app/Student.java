package Contructor.app;
public class Student {
    private int id;
    private String name;
    private int age;

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    //     public static void main(String[] args){
    //     Student student = new Student(1, "Alice", 20);
    //     System.out.println("Student ID: " + student.getId());
    //     System.out.println("Student Name: " + student.getName());
    //     System.out.println("Student Age: " + student.getAge());
    // }

}

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student(1, "Alice", 20);
        Student student2 = new Student(2, "Bob", 22);

        System.out.println("Student 1: ID=" + student1.getId() + ", Name=" + student1.getName() + ", Age=" + student1.getAge());
        System.out.println("Student 2: ID=" + student2.getId() + ", Name=" + student2.getName() + ", Age=" + student2.getAge());
    }
}