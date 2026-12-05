package retail;

public class Store {
    private String storeId;
    private String storeName;
    private String location;

    public Store(String storeId, String storeName, String location) {
        if (storeId == null || storeId.isBlank() || storeName == null || storeName.isBlank()) {
            throw new IllegalArgumentException("Store ID and name are required.");
        }
        this.storeId = storeId;
        this.storeName = storeName;
        this.location = location;
    }

    // Getters and setters
    public String getStoreId() {
        return storeId;
    }

    public String getStoreName() {
        return storeName;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return "Store ID: " + storeId 
                + ", Name: " + storeName 
                + ", Location: " + location;
    }
}
