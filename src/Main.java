public class Main {
    public static void main(String[] args) {
        Client client = new ProfessionalClient("C123", "TechCorp", "VAT123", "REG456",
                12000000);
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(new CartItem(Product.HIGH_END_PHONE, 2));
        cart.addItem(new CartItem(Product.LAPTOP, 1));
        CartCalculator calculator = new CartCalculator(client);
        double total = calculator.calculateTotal(cart);
        System.out.println("Total: EUR " + total);
    }
}