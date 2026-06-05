import java.util.Scanner;

public class Employee {
    private String employeeName;
    static int count = 0;

    Employee(String employeeName) {
        this.employeeName = employeeName;
        count++;
    }

    void display() {
        System.out.println("Employee Name: " + employeeName);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Employee 1 Name:");
        String name1 = scanner.next();

        System.out.println("Enter Employee 2 Name:");
        String name2 = scanner.next();

        Employee e1 = new Employee(name1);
        Employee e2 = new Employee(name2);

        e1.display();
        e2.display();

        System.out.println("Total Employees: " + count);
    }
}