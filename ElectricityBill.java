import java.util.Scanner;
// Interface
interface BillCalculator {
    void calculateBill(int units);
}
// Domestic Customer Class
class Domestic implements BillCalculator {
    public void calculateBill(int units) {
        double bill = 0;
        if (units <= 100) {
            bill = units * 3.0;
        }
        else if (units <= 200) {
            bill = (100 * 3.0) + (units - 100) * 5.0;
        }
        else {
            bill = (100 * 3.0) + (100 * 5.0)
                   + (units - 200) * 7.0;
        }
        System.out.println("Customer Type: Domestic");
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Electricity Bill: Rs. " + bill);
    }
}
// Commercial Customer Class
class Commercial implements BillCalculator {
    public void calculateBill(int units) {
        double bill = 0;
        if (units <= 100) {
            bill = units * 5.0;
        }
        else if (units <= 200) {
            bill = (100 * 5.0) + (units - 100) * 7.0;
        }
        else {
            bill = (100 * 5.0) + (100 * 7.0)
                   + (units - 200) * 10.0;
        }
        System.out.println("Customer Type: Commercial");
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Electricity Bill: Rs. " + bill);
    }
}
// Main Class
public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("===== ELECTRICITY BILL GENERATOR =====");
            System.out.println("1. Domestic Customer");
            System.out.println("2. Commercial Customer");
            System.out.print("Enter Customer Type: ");
            int choice = sc.nextInt();
            System.out.print("Enter Electricity Units: ");
            int units = sc.nextInt();
            // Exception handling
            if (units < 0) {
                throw new IllegalArgumentException(
                    "Units cannot be negative!"
                );
            }
           BillCalculator customer;
            if (choice == 1) {
                customer = new Domestic();
            }
            else if (choice == 2) {
                customer = new Commercial();
            }
            else {
                throw new IllegalArgumentException(
                    "Invalid Customer Type!"
                );
            }
            // Interface reference
            customer.calculateBill(units);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Invalid Input! Please enter numbers.");
        }
        sc.close();
    }
}






