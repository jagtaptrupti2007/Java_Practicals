import java.util.Scanner;
// Class 1: Stock Exchange
class StockExchange {
    int availableShares = 100;
    int sharePrice = 500;
    // Synchronized method
    synchronized void purchaseShares(String buyerName, int quantity) {
        System.out.println("\n" + buyerName
                + " is trying to purchase shares...");
        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
        }
        else if (quantity <= availableShares) {
            System.out.println(buyerName
                    + " purchased " + quantity
                    + " shares successfully.");
            int total = quantity * sharePrice;
            System.out.println("Total Amount: Rs. " + total);
            availableShares = availableShares - quantity;
            System.out.println("Remaining Shares: "
                    + availableShares);
        }
        else {
            System.out.println("Sorry " + buyerName
                    + "! Not enough shares available.");
        }
    }
}
// Class 2: Buyer Thread
class Buyer extends Thread {
    StockExchange market;
    String buyerName;
    int quantity;
    Buyer(StockExchange market, String buyerName, int quantity) {
        this.market = market;
        this.buyerName = buyerName;
        this.quantity = quantity;
    }
    @Override
    public void run() {
        market.purchaseShares(buyerName, quantity);
    }
}
// Class 3: Main Class
public class ShareMarket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Create Stock Exchange object
        StockExchange market = new StockExchange();
        System.out.println("================================");
        System.out.println("     SHARE MARKET APPLICATION");
        System.out.println("================================");
        System.out.println("Available Shares: "
                + market.availableShares);
        System.out.println("Price Per Share: Rs. "
                + market.sharePrice);
        System.out.print("\nEnter number of buyers: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid number of buyers!");
            sc.close();
            return;
        }
        Buyer[] buyers = new Buyer[n];
        // Accept buyer details
        for (int i = 0; i < n; i++) {
            System.out.println("\nBuyer " + (i + 1));
            System.out.print("Enter buyer name: ");
            String name = sc.next();
            System.out.print("Enter number of shares: ");
            int quantity = sc.nextInt();
            buyers[i] = new Buyer(market, name, quantity);
        }
        // Start all buyer threads
        System.out.println("\n===== TRANSACTION STARTED =====");
        for (int i = 0; i < n; i++) {
            buyers[i].start();
        }
        // Wait for all threads to finish
        for (int i = 0; i < n; i++) {
            try {
                buyers[i].join();
            }
            catch (InterruptedException e) {
                System.out.println("Thread interrupted!");
                Thread.currentThread().interrupt();
                break;
            }
        }
        // Final details
        System.out.println("\n================================");
        System.out.println("       FINAL SHARE DETAILS");
        System.out.println("================================");
        System.out.println("Total Available Shares: "
                + market.availableShares);
        System.out.println("\nAll transactions completed!");
        sc.close();
    }
}
