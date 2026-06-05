import java.util.Scanner;

public class Student {
    int rollNo;
    private String name;

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    void display() {
        System.out.println("Student Details:");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Student 1 Roll No:");
        int roll1 = scanner.nextInt();
        System.out.println("Enter Student 1 Name:");
        String name1 = scanner.next();

        System.out.println("Enter Student 2 Roll No:");
        int roll2 = scanner.nextInt();
        System.out.println("Enter Student 2 Name:");
        String name2 = scanner.next();

        Student s1 = new Student(roll1, name1);
        Student s2 = new Student(roll2, name2);

        s1.display();
        s2.display();
    }
}