import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Product, Integer> products = new HashMap<>();

    public void addProduct(Product product, int quantity) {
        if (products.containsKey(product)) {
            products.put(product, products.get(product) + quantity);
        } else {
            products.put(product, quantity);
        }
    }

    public double getTotalPrice() {
        double totalPrice = 0;

        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            totalPrice += product.getPrice() * quantity;
        }

        return totalPrice;
    }

    public int getProductCount() {
        int quantityInCart = 0;

        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            quantityInCart += entry.getValue();
        }

        return quantityInCart;
    }
}
