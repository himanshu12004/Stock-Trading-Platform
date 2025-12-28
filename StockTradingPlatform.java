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

class User {
    String name;
    double balance;
    HashMap<String, Integer> portfolio = new HashMap<>();

    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Available stocks
        HashMap<String, Stock> stocks = new HashMap<>();
        stocks.put("TCS", new Stock("TCS", 3500));
        stocks.put("INFY", new Stock("INFY", 1500));
        stocks.put("WIPRO", new Stock("WIPRO", 500));

        // User
        User user = new User("Himanshu", 10000);

        while (true) {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks:");
                    for (Stock s : stocks.values()) {
                        System.out.println(s.name + " - ₹" + s.price);
                    }
                    break;

                case 2:
                    System.out.print("Enter stock name: ");
                    String buyStock = sc.next().toUpperCase();

                    if (!stocks.containsKey(buyStock)) {
                        System.out.println("Stock not found!");
                        break;
                    }

                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    double totalCost = stocks.get(buyStock).price * buyQty;

                    if (user.balance >= totalCost) {
                        user.balance -= totalCost;
                        user.portfolio.put(
                                buyStock,
                                user.portfolio.getOrDefault(buyStock, 0) + buyQty
                        );
                        System.out.println("Stock bought successfully!");
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;

                case 3:
                    System.out.print("Enter stock name: ");
                    String sellStock = sc.next().toUpperCase();

                    if (!user.portfolio.containsKey(sellStock)) {
                        System.out.println("You don't own this stock!");
                        break;
                    }

                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    int ownedQty = user.portfolio.get(sellStock);

                    if (sellQty > ownedQty) {
                        System.out.println("Not enough shares to sell!");
                    } else {
                        double sellAmount = stocks.get(sellStock).price * sellQty;
                        user.balance += sellAmount;

                        if (sellQty == ownedQty) {
                            user.portfolio.remove(sellStock);
                        } else {
                            user.portfolio.put(sellStock, ownedQty - sellQty);
                        }
                        System.out.println("Stock sold successfully!");
                    }
                    break;

                case 4:
                    System.out.println("\nYour Portfolio:");
                    if (user.portfolio.isEmpty()) {
                        System.out.println("No stocks purchased yet.");
                    } else {
                        for (String key : user.portfolio.keySet()) {
                            System.out.println(key + " - " + user.portfolio.get(key) + " shares");
                        }
                    }
                    System.out.println("Balance: ₹" + user.balance);
                    break;

                case 5:
                    System.out.println("Thank you for using Stock Trading Platform!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
