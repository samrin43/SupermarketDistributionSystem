package retail;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InventoryManager {
    private final Map<String, Product> products;
    private final Map<String, Supplier> suppliers;
    private final Map<String, Store> stores;
    private final Map<String, DistributionCentre> centres;
    private final Map<String, StockRecord> stockRecords;

    public InventoryManager() {
        products = new HashMap<>();
        suppliers = new HashMap<>();
        stores = new HashMap<>();
        centres = new HashMap<>();
        stockRecords = new HashMap<>();
    }

    // Generate a unique key for each product and location.
    private String stockKey(String productId, String locationId) {
        return productId + "|" + locationId; 
    }

    //Add a new product.
    public boolean addProduct(Product product) {
        if (product == null || products.containsKey(product.getProductId())) {
            return false; // Product already exists or is null
        }
        products.put(product.getProductId(), product);
        return true;
    }

    //Remove a product and its stock records.
    public boolean removeProduct(String productId) {
        if (products.remove(productId) == null) {
            return false; // Product does not exist
        }
        // Remove associated stock records
        stockRecords.values().removeIf(record -> record.getProductId().equals(productId));
        return true;
    }

    // search for a product by its ID.
    public Product findProduct(String productId) {
        return products.get(productId);
    }

    // Return all registered products.
    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    //Add a supplier.
    public boolean addSupplier(Supplier supplier) {
        if (supplier == null || suppliers.containsKey(supplier.getSupplierId())) {
            return false; // Supplier already exists or is null
        }
        suppliers.put(supplier.getSupplierId(), supplier);
        return true;
    }

    // Add a Supermarket Store.
    public boolean addStore(Store store) {
        if (store == null || stores.containsKey(store.getStoreId()) || centres.containsKey(store.getStoreId())) {
            return false; // Store already exists or is null
        }
        stores.put(store.getStoreId(), store);
        return true;
    }
    
    // Remove a store and its stock records.
    public boolean removeStore(String storeId) {
        if (stores.remove(storeId) == null) {
            return false; // Store does not exist
        }
        // Remove associated stock records
        stockRecords.values().removeIf(record -> record.getLocationId().equals(storeId));
        return true;
    }

    // Add a Distribution Centre.
    public boolean addDistributionCentre(DistributionCentre centre) {
        if (centre == null || centres.containsKey(centre.getCentreId()) || stores.containsKey(centre.getCentreId())) {
            return false; // Centre already exists or is null
        }
        centres.put(centre.getCentreId(), centre);
        return true;
    }

    // Add stock to a product at a specific location (store or distribution center).
    public boolean addStock(String productId, String locationId, int quantity) {
        if (quantity <= 0 || !products.containsKey(productId)) {
            return false; // Invalid quantity or product does not exist
        }
        if (!stores.containsKey(locationId) && !centres.containsKey(locationId)) {
            return false; // Location does not exist
        }

        String key = stockKey(productId, locationId);
        StockRecord record = stockRecords.get(key);

        if (record == null) {
            stockRecords.put(key, 
                new StockRecord(productId, locationId, quantity));
        } else {
            try {
                record.increaseStock(quantity);
            } catch (ArithmeticException e) {
                return false; // Overflow occurred
            }
        }
        return true;
    }

    // Update stock to an exact quantity.*
    public boolean updateStock(String productId, String locationId, int quantity) {
        if (quantity < 0 || !products.containsKey(productId)) {
            return false; // Invalid quantity or product does not exist
        }
        if (!stores.containsKey(locationId) && !centres.containsKey(locationId)) {
            return false; // Location does not exist
        }

        String key = stockKey(productId, locationId);
        StockRecord record = stockRecords.get(key);

        if (record == null) {
            stockRecords.put(key, new StockRecord(productId, locationId, quantity));
        } else {
            record.setQuantity(quantity);
        }
        return true;
    }

    // Find stock quantity at a particular location.*
    public int getStock(String productId, String locationId) {
        StockRecord record = stockRecords.get(stockKey(productId, locationId));
        return record == null ? 0 : record.getQuantity();
    }

    // Find all products below a stock threshold. 
    public List<StockRecord> findlowStock(int threshold) {
        List<StockRecord> results = new ArrayList<>();
        if (threshold < 0) {
                return results;
        }
        for (StockRecord record : stockRecords.values()) {
            if (record.getQuantity() < threshold) {
                results.add(record);
            }
        }
        return results;
    }

    // Find distribution centres holding a specific product.
    public List<DistributionCentre> findStockSources(String productId) {
        List<DistributionCentre> results = new ArrayList<>();
        if (!products.containsKey(productId)) {
            return results;
        }
        for (DistributionCentre centre : centres.values()) {
            if (getStock(productId, centre.getCentreId()) > 0) {
                results.add(centre);
            }
        }
        return results;
    }

    //Display all stock records.
    public List<StockRecord> getAllStockRecords() {
        return new ArrayList<>(stockRecords.values());
    }

    //Get all stores.
    public List<Store> getAllStores() {
        return new ArrayList<>(stores.values());
    }

    //Get all distribution centres.
    public List<DistributionCentre> getAllCentres() {
        return new ArrayList<>(centres.values());
    }

    // Search for products by category.
    public List<Product> searchProductsByCategory(Category category) {
        List<Product> results = new ArrayList<>();
        for (Product product : products.values()) {
            if (product.getCategory() == category) {
                results.add(product);
            }
        }
        return results;
    }
}
