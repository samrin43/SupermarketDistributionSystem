package retail;

public class StockRecord {
    private String productId;
    private String locationId;
    private int quantity;

    public StockRecord(String productId, String locationId, int quantity) {
        if (productId == null || productId.isBlank() || locationId == null || locationId.isBlank() || quantity < 0) {
            throw new IllegalArgumentException("Invalid stock record.");
        }
        this.productId = productId;
        this.locationId = locationId;
        this.quantity = quantity;
    }

    // Getters and setters
    public String getProductId() {
        return productId;
    }

    public String getLocationId() {
        return locationId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }
        this.quantity = quantity;
    }

    public void increaseStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        quantity = Math.addExact(quantity, amount);
    }

    public boolean decreaseStock(int amount) {
        if (amount <= 0 || amount > quantity) {
            return false; // Not enough stock to decrease or invalid amount
        }
        quantity -= amount;
        return true;
        }

    @Override
    public String toString() {
        return "Product: " + productId 
                + ", Location: " + locationId 
                + ", Quantity: " + quantity;
    }
    
}
