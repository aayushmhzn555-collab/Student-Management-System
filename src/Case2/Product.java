package Case2;

public class Product {

    private String id;
    private String productName;
    private double cost;
    private int quantityAvailable;

    public Product(String id, String productName, double cost, int quantityAvailable) {
        this.id = id;
        this.productName = productName;
        this.cost = cost;
        this.quantityAvailable = quantityAvailable;
    }

    public void displayInfo() {
        System.out.println(id + " | " + productName + " | Price: Rs." + cost + " | Available: " + quantityAvailable);
    }

    public boolean isAvailable(int requestedQuantity) {
        return quantityAvailable >= requestedQuantity;
    }

    public double getCost() {
        return cost;
    }

    public String getProductName() {
        return productName;
    }

	public void getDetails() {
		
	}

	public boolean checkAvailability(int quantity) {

		return false;
	}

	public Integer getPrice() {
		return null;
	}
}
