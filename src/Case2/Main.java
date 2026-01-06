package Case2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Product smartphone = new Product("P101", "Smartphone", 45000, 10);
        Product headphones = new Product("P102", "Headphones", 2500, 25);
        Product charger = new Product("P103", "Charger", 800, 30);

        List<Product> products = new ArrayList<>();
        products.add(smartphone);
        products.add(headphones);
        products.add(charger);

        Customer customer = new Customer("C101", "Aayush", "aayush@gmail.com", "pass123");

        customer.registerCustomer();
        if (customer.loginCustomer("aayush@gmail.com", "pass123")) {

            customer.displayProducts(products);

            customer.addItemToCart(smartphone, 1);
            customer.addItemToCart(headphones, 2);
            
        customer.getCart().showCart();

            customer.checkoutCart();
        }
    }
}
