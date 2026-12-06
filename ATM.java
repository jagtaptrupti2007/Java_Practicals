import java.util.Scanner;
// Custom Checked Exception
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
// Account Class
class Account {
  // Encapsulation: Private data members
    private int accountNumber;
    private String accountHolder;
    private double balance;
    // Static data member
    static int userCount;
    // Static block
    static {
        userCount = 0;
        System.out.println("Welcome to ATM Machine!");
    }
    // Constructor
    Account(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    // Deposit method
    void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit amount must be positive!"
            );
        }
        balance += amount;
        userCount++;
        System.out.println("Amount deposited: Rs. " + amount);
    }
    // Withdrawal method
    void withdraw(double amount)
            throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be positive!"
            );
        }
        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient Balance! Withdrawal failed."
            );
        }
        balance -= amount;
        userCount++;
        System.out.println("Amount withdrawn: Rs. " + amount);
    }
    // Balance inquiry method
    void checkBalance() {
        userCount++;
        System.out.println("Available Balance: Rs. " + balance);
    }
    // Static method
    static void displayUserCount() {
        System.out.println(
            "Total ATM Transactions: " + userCount
        );
    }
    // Display account details
    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
    }
}
// Main Class
public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Creating Account object
        Account acc = new Account(101, "Anushka", 5000);
        acc.displayDetails();
        int choice;
        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Transaction Count");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid choice! Please enter a number.");
                sc.nextLine();
                choice = 0;
                continue;
            }
            choice = sc.nextInt();
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: ");
                        if (!sc.hasNextDouble()) {
                            System.out.println("Invalid amount! Please enter a number.");
                            sc.nextLine();
                            break;
                        }
                        double deposit = sc.nextDouble();
                        acc.deposit(deposit);
                        break;
                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        if (!sc.hasNextDouble()) {
                            System.out.println("Invalid amount! Please enter a number.");
                            sc.nextLine();
                            break;
                        }
                        double withdraw = sc.nextDouble();
                        acc.withdraw(withdraw);
                        break;
                    case 3:
                        acc.checkBalance();
                        break;
                    case 4:
                        Account.displayUserCount();
                        break;
                    case 5:
                        System.out.println("Thank you for using ATM!");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (InsufficientBalanceException e) {
                System.out.println("Custom Exception: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Unchecked Exception: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Input Exception: Invalid input!");
                sc.nextLine();
            }
        } while (choice != 5);
        sc.close();
    }
}
