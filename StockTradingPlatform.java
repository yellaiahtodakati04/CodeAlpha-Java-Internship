import java.util.HashMap;
import java.util.Scanner;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Market Stocks
        Stock tata = new Stock("TATA", 800);
        Stock infosys = new Stock("INFOSYS", 1500);
        Stock reliance = new Stock("RELIANCE", 2500);

        double balance = 10000;
        HashMap<String, Integer> portfolio = new HashMap<>();

        int choice;

        do {

            System.out.println("\n========== STOCK TRADING PLATFORM ==========");
            System.out.println("1. Display Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks");
                    System.out.println("1. TATA      - Rs.800");
                    System.out.println("2. INFOSYS   - Rs.1500");
                    System.out.println("3. RELIANCE  - Rs.2500");
                    break;

                case 2:

                    System.out.print("Select Stock (1-3): ");
                    int buy = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    Stock selected = null;

                    if (buy == 1)
                        selected = tata;
                    else if (buy == 2)
                        selected = infosys;
                    else if (buy == 3)
                        selected = reliance;
                    else {
                        System.out.println("Invalid Stock.");
                        break;
                    }

                    double cost = selected.price * qty;

                    if (cost <= balance) {
                        balance -= cost;

                        if (portfolio.containsKey(selected.name))
                            portfolio.put(selected.name, portfolio.get(selected.name) + qty);
                        else
                            portfolio.put(selected.name, qty);

                        System.out.println("Stock Purchased Successfully.");
                    } else {
                        System.out.println("Insufficient Balance.");
                    }

                    break;

                case 3:

                    System.out.print("Select Stock (1-3): ");
                    int sell = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    Stock sellStock = null;

                    if (sell == 1)
                        sellStock = tata;
                    else if (sell == 2)
                        sellStock = infosys;
                    else if (sell == 3)
                        sellStock = reliance;
                    else {
                        System.out.println("Invalid Stock.");
                        break;
                    }

                    if (!portfolio.containsKey(sellStock.name)) {
                        System.out.println("You don't own this stock.");
                    } else {

                        int owned = portfolio.get(sellStock.name);

                        if (owned >= sellQty) {

                            portfolio.put(sellStock.name, owned - sellQty);

                            if (portfolio.get(sellStock.name) == 0)
                                portfolio.remove(sellStock.name);

                            balance += sellStock.price * sellQty;

                            System.out.println("Stock Sold Successfully.");

                        } else {
                            System.out.println("Not enough shares.");
                        }
                    }

                    break;

                case 4:

                    System.out.println("\n========== PORTFOLIO ==========");
                    System.out.println("Balance : Rs." + balance);

                    if (portfolio.isEmpty()) {
                        System.out.println("No Stocks Purchased.");
                    } else {

                        for (String stock : portfolio.keySet()) {
                            System.out.println(stock + " : " + portfolio.get(stock) + " Shares");
                        }
                    }

                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice.");

            }

        } while (choice != 5);

        sc.close();
    }
}