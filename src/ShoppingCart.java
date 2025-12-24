import java.util.ArrayList;
import java.util.List;
public class ShoppingCart {
    private final List<CartItem> items = new ArrayList<>();
    public void addItem(CartItem item) {
        items.add(item);
    }
    public List<CartItem> getItems() {
        return items;
    }
}
