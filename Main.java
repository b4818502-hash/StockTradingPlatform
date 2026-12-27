public class Main {
    public static void main(String[] args) {

        Stock stock = new Stock("TCS", "Tata Consultancy", 3500.0);

        User user = new User(101, "Varsha", 10000.0);

        Portfolio portfolio = new Portfolio();

        Transaction transaction = new Transaction();

        System.out.println("===== STOCK TRADING PLATFORM =====");

        System.out.println("User: " + user.getName());
        System.out.println("Initial Balance: " + user.getBalance());

        System.out.println("\n--- BUY STOCK ---");

        transaction.buy(user, stock, portfolio, 2);

        System.out.println("Shares Owned: " + portfolio.getQuantity());
        System.out.println("Remaining Balance: " + user.getBalance());

        System.out.println("\n--- SELL STOCK ---");

        transaction.sell(user, stock, portfolio, 1);

        System.out.println("Shares Owned: " + portfolio.getQuantity());
        System.out.println("Final Balance: " + user.getBalance());

        System.out.println("\n===== PROJECT COMPLETED =====");
    }
}