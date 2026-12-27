public class Transaction {

    public void buy(User user, Stock stock,
                    Portfolio portfolio, int qty) {

        double total = stock.getPrice() * qty;

        if (qty <= 0) {
            System.out.println("Invalid quantity");
        }
        else if (user.getBalance() >= total) {
            user.deductBalance(total);
            portfolio.buyStock(qty);
            System.out.println("Stock purchased successfully!");
        }
        else {
            System.out.println("Insufficient balance!");
        }
    }

    public void sell(User user, Stock stock,
                     Portfolio portfolio, int qty) {

        if (qty <= 0 || qty > portfolio.getQuantity()) {
            System.out.println("Invalid quantity!");
        }
        else {
            double total = stock.getPrice() * qty;
            user.addBalance(total);
            portfolio.sellStock(qty);
            System.out.println("Stock sold successfully!");
        }
    }
}

