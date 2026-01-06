package Case2;

import java.util.List;

public class Customer {

    private String id;
    private String fullName;
    private String emailAddress;
    private String password;
    private ShoppingCart shoppingCart;

    public Customer(String id, String fullName, String emailAddress, String password) {
        this.id = id;
        this.fullName = fullName;
        this.emailAddress = emailAddress;
        this.password = password;
        this.shoppingCart = new ShoppingCart();
    }

    public void registerCustomer() {
        System.out.println("Customer successfully registered: " + fullName);
    }

    public boolean loginCustomer(String inputEmail, String inputPassword) {
        if (emailAddress.equals(inputEmail) && password.equals(inputPassword)) {
            System.out.println("Login successful. Welcome " + fullName + "!");
            return true;
        }
        System.out.println("Login failed. Please check your email or password.");
        return false;
    }

    public void displayProducts(List<Product> products) {
        System.out.println("\n--- Available Products ---");
        for (Product product : products) {
            product.getDetails();
        }
    }

    public void addItemToCart(Product product, int quantity) {
        if (product.checkAvailability(quantity)) {
            shoppingCart.addItem(product, quantity);
        } else {
            System.out.println("Sorry, insufficient stock for " + product.getProductName());
        }
    }

    public void checkoutCart() {
        System.out.println("\nCheckout completed successfully!");
    }

    public ShoppingCart getCart() {
        return shoppingCart;
    }
}
