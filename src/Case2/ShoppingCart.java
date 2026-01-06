package Case2;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {

    private Map<Product, Integer> itemsInCart = new HashMap<>();
    private double totalAmount = 0.0;

    public void addItem(Product product, int quantity) {
        itemsInCart.put(product, itemsInCart.getOrDefault(product, 0) + quantity);
        updateTotalAmount();
        System.out.println(quantity + " x " + product.getProductName() + " added to your cart.");
    }
    public void removeItem(Product product) {
        if (itemsInCart.containsKey(product)) {
            itemsInCart.remove(product);
            updateTotalAmount();
            System.out.println(product.getProductName() + " removed from your cart.");
        } else {
            System.out.println(product.getProductName() + " is not in your cart.");
        }
    }

    private void updateTotalAmount() {
        totalAmount = 0.0;
        for (Map.Entry<Product, Integer> entry : itemsInCart.entrySet()) {
            totalAmount += entry.getKey().getPrice() * entry.getValue();
        }
    }

    public void showCart() {
        System.out.println("\n--- Your Shopping Cart ---");
        for (Map.Entry<Product, Integer> entry : itemsInCart.entrySet()) {
            System.out.println(entry.getKey().getProductName() + " x " + entry.getValue());
        }
        System.out.println("Total Amount: Rs." + totalAmount);
    }
}
