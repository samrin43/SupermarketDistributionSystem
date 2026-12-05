package retail;

public class Product {
    private String productId;
    private String productName;
    private Category category;
    private double price;
    private String supplierId;
    private int dailyDemand;

    public Product(String productId, String productName, 
        Category category, double price, 
        String supplierId, int dailyDemand) {
        if (productId == null || productId.isBlank() || productName == null || productName.isBlank()){
            throw new IllegalArgumentException("Product ID and name are required.");
        }
        if (category == null || price < 0 || dailyDemand < 0) {
            throw new IllegalArgumentException("Invalid product information.");
        }
        
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.supplierId = supplierId;
        this.dailyDemand = dailyDemand;
    }

    // Getters and setters
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public Category getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public int getDailyDemand() {
        return dailyDemand;
    }

    public void setDailyDemand(int dailyDemand) {
        if (dailyDemand < 0) {
            throw new IllegalArgumentException("Demand cannot be negative.");
        }
        this.dailyDemand = dailyDemand;
    }

    @Override
    public String toString() {
        return "Product ID: " + productId 
                + ", Name: " + productName 
                + ", Category: " + category 
                + ", Price: £" + price  
                + ", Daily Demand: " + dailyDemand;
    }
}
