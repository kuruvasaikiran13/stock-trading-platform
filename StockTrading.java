import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class StockTrading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Market data
        String[] stockNames = {"TCS", "INFY", "RELIANCE", "HDFCBANK"};
        double[] stockPrices = {3800.50, 1450.25, 2500.75, 1600.10};

        // Portfolio
        int[] sharesOwned = new int[stockNames.length];
        double balance;

        System.out.print("Enter your starting balance: ₹");
        balance = sc.nextDouble();

        while (true) {
            System.out.println("\n=== STOCK TRADING MENU ===");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("\n--- Market Data ---");
                for (int i = 0; i < stockNames.length; i++) {
                    System.out.println((i + 1) + ". " + stockNames[i] + " - ₹" + stockPrices[i]);
                }
            } else if (choice == 2) {
                System.out.println("Enter stock number to BUY (1-4): ");
                int num = sc.nextInt() - 1;
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();
                double cost = stockPrices[num] * qty;

                if (cost <= balance) {
                    balance -= cost;
                    sharesOwned[num] += qty;
                    System.out.println("✅ Bought " + qty + " shares of " + stockNames[num]);
                } else {
                    System.out.println("❌ Not enough balance!");
                }
            } else if (choice == 3) {
                System.out.println("Enter stock number to SELL (1-4): ");
                int num = sc.nextInt() - 1;
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                if (qty <= sharesOwned[num]) {
                    sharesOwned[num] -= qty;
                    double gain = stockPrices[num] * qty;
                    balance += gain;
                    System.out.println("✅ Sold " + qty + " shares of " + stockNames[num]);
                } else {
                    System.out.println("❌ Not enough shares!");
                }
            } else if (choice == 4) {
                System.out.println("\n--- Portfolio ---");
                System.out.println("Balance: ₹" + String.format("%.2f", balance));
                double totalValue = balance;
                for (int i = 0; i < stockNames.length; i++) {
                    double value = sharesOwned[i] * stockPrices[i];
                    totalValue += value;
                    System.out.println(stockNames[i] + ": " + sharesOwned[i] + " shares (₹" + value + ")");
                }
                System.out.println("Total Portfolio Value: ₹" + String.format("%.2f", totalValue));
            } else if (choice == 5) {
                System.out.println("Thank you for using Stock Trader!");
                break;
            } else {
                System.out.println("❌ Invalid choice!");
            }
        }

        sc.close();
    }
}