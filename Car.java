import java.util.Scanner;

public class Car {
    private String brand;
    private double price;

    static String company = "ABC Motors";

    Car(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    void display() {
        System.out.println("Company: " + company);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Car 1 Brand:");
        String brand1 = scanner.next();
        System.out.println("Enter Car 1 Price:");
        double price1 = scanner.nextDouble();

        System.out.println("Enter Car 2 Brand:");
        String brand2 = scanner.next();
        System.out.println("Enter Car 2 Price:");
        double price2 = scanner.nextDouble();

        System.out.println("Enter Car 3 Brand:");
        String brand3 = scanner.next();
        System.out.println("Enter Car 3 Price:");
        double price3 = scanner.nextDouble();

        Car c1 = new Car(brand1, price1);
        Car c2 = new Car(brand2, price2);
        Car c3 = new Car(brand3, price3);

        c1.display();
        c2.display();
        c3.display();
    }
}