public class Portfolio {

    private int quantity = 0;

    public void buyStock(int qty) {
        quantity += qty;
    }

    public void sellStock(int qty) {
        quantity -= qty;
    }

    public int getQuantity() {
        return quantity;
    }
}