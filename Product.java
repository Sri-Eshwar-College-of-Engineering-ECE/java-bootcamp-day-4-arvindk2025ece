import java.util.Scanner;

public class Product {
    int productId;
    private String productName;

    static int totalProducts = 0;

    Product(int productId, String productName) {
        this.productId = productId;
        this.productName = productName;
        totalProducts++;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Product 1 ID:");
        int id1 = scanner.nextInt();
        System.out.println("Enter Product 1 Name:");
        String name1 = scanner.next();

        System.out.println("Enter Product 2 ID:");
        int id2 = scanner.nextInt();
        System.out.println("Enter Product 2 Name:");
        String name2 = scanner.next();

        Product p1 = new Product(id1, name1);
        Product p2 = new Product(id2, name2);

        p1.display();
        p2.display();

        System.out.println("Total Products Created: " + totalProducts);
    }
}