import java.util.Scanner;

public class BankAccount {
    private long accountNumber;
    private double balance;

    static String bankName = "State Bank";

    BankAccount(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Account 1 Number:");
        long acc1 = scanner.nextLong();
        System.out.println("Enter Account 1 Balance:");
        double bal1 = scanner.nextDouble();

        System.out.println("Enter Account 2 Number:");
        long acc2 = scanner.nextLong();
        System.out.println("Enter Account 2 Balance:");
        double bal2 = scanner.nextDouble();

        BankAccount b1 = new BankAccount(acc1, bal1);
        BankAccount b2 = new BankAccount(acc2, bal2);

        b1.display();
        b2.display();
    }
}