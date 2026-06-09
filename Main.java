import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class Main {

    static ArrayList<Stock> market = new ArrayList<>();
    static HashMap<String, Integer> portfolio = new HashMap<>();
    static double balance;

    static void displayStocks() {
        System.out.println("\nAvailable Stocks:");
        for (Stock s : market) {
            System.out.println(s.name + " -> ₹" + s.price);
        }
    }

    static void buyStock(Scanner sc) {
        System.out.print("Enter Stock Name: ");
        String stockName = sc.next();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        for (Stock s : market) {

            if (s.name.equalsIgnoreCase(stockName)) {

                double cost = s.price * qty;

                if (cost > balance) {
                    System.out.println("Insufficient Balance!");
                    return;
                }

                balance -= cost;

                portfolio.put(
                        s.name,
                        portfolio.getOrDefault(s.name, 0) + qty);

                System.out.println("Stock Purchased Successfully!");
                return;
            }
        }

        System.out.println("Stock Not Found!");
    }

    static void sellStock(Scanner sc) {

        System.out.print("Enter Stock Name: ");
        String stockName = sc.next();

        if (!portfolio.containsKey(stockName)) {
            System.out.println("You do not own this stock!");
            return;
        }

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        if (portfolio.get(stockName) < qty) {
            System.out.println("Not enough shares!");
            return;
        }

        for (Stock s : market) {

            if (s.name.equalsIgnoreCase(stockName)) {

                balance += s.price * qty;

                int remaining = portfolio.get(stockName) - qty;

                if (remaining == 0)
                    portfolio.remove(stockName);
                else
                    portfolio.put(stockName, remaining);

                System.out.println("Stock Sold Successfully!");
                return;
            }
        }
    }

    static void viewPortfolio() {

        System.out.println("\n===== PORTFOLIO =====");
        System.out.println("Current Balance: ₹" + balance);

        if (portfolio.isEmpty()) {
            System.out.println("No Stocks Purchased Yet!");
            return;
        }

        double totalValue = balance;

        for (String stock : portfolio.keySet()) {

            int qty = portfolio.get(stock);

            double price = 0;

            for (Stock s : market) {
                if (s.name.equals(stock)) {
                    price = s.price;
                    break;
                }
            }

            System.out.println(stock + " : " + qty + " shares");

            totalValue += qty * price;
        }

        System.out.println("Total Portfolio Value = ₹" + totalValue);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Initial Balance: ₹");
        balance = sc.nextDouble();

        System.out.print("Enter Number of Stocks: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nStock " + i);

            System.out.print("Enter Stock Name: ");
            String name = sc.next();

            System.out.print("Enter Stock Price: ");
            double price = sc.nextDouble();

            market.add(new Stock(name, price));
        }

        while (true) {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayStocks();
                    break;

                case 2:
                    buyStock(sc);
                    break;

                case 3:
                    sellStock(sc);
                    break;

                case 4:
                    viewPortfolio();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}