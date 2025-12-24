public class CartCalculator {
    private final Client client;
    public CartCalculator(Client client) {
        this.client = client;
    }
    public double calculateTotal(ShoppingCart cart) {
        return cart.getItems().stream()
                .mapToDouble(item -> item.getProduct().getPrice(client) *
                        item.getQuantity())
                .sum();
    }
}