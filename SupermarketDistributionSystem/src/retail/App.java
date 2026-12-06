package retail;

import java.time.LocalDateTime;
import java.util.List;

public class App {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();

        System.out.println("===================================");
        System.out.println("==Supermarket Distribution System==");
        System.out.println("===================================");

        //Add suppliers.
        Supplier supplier1 = new Supplier("SUP001", "Fresh Foods Ltd", "07123456789");
        manager.addSupplier(supplier1);

        // Add products.
        Product product1 = new Product("P001", "Milk", Category.DAIRY, 1.50, "SUP001", 100);
        Product product2 = new Product("P002", "Bread", Category.BAKERY, 1.20, "SUP001", 80);
        Product product3 = new Product("P003", "Apples", Category.FRUITS_AND_VEGETABLES, 2.00, "SUP001", 60);
        manager.addProduct(product1);
        manager.addProduct(product2);
        manager.addProduct(product3);

        // Add distribution centres.
        DistributionCentre centre1 = new DistributionCentre("DC001", "London Distribution Centre", "London");
        manager.addDistributionCentre(centre1);

        // Add stores.
        Store store1 = new Store("S001", "Manchester Supermarket", "Manchester");
        Store store2 = new Store("S002", "Birmingham Supermarket", "Birmingham");
        manager.addStore(store1);
        manager.addStore(store2);

        // Add stock.
        manager.addStock("P001", "DC001", 500); // 500 units of Milk in London Distribution Centre
        manager.addStock("P002", "DC001", 300); // 300 units of Bread in London Distribution Centre
        manager.addStock("P003", "DC001", 200); // 200 units of Apples in London Distribution Centre

        manager.addStock("P001", "S001", 20); // 20 units of Milk in Manchester Supermarket
        manager.addStock("P002", "S001", 10);  // 10 units of Bread in Manchester Supermarket
        manager.addStock("P001", "S002", 5);  // 5 units of Apples in Birmingham Supermarket

        // Display products.
        System.out.println("\n REGISTERED PRODUCTS");
        for (Product product : manager.getAllProducts()) {
            System.out.println(product);
        }

        //Display inventory.
        System.out.println("\nCURRENT STOCK RECORDS");
        for (StockRecord record : manager.getAllStockRecords()) {
            System.out.println(record);
        }

        // Display low stock.
        System.out.println("\nLOW STOCK RECORDS (Below 15)");
        for (StockRecord record : manager.findlowStock(15)) {
            System.out.println(record);
        }

        // Find stock sources.
        System.out.println("\nDISTRIBUTION CENTRES HOLDING MILK");
        for (DistributionCentre centre : manager.findStockSources("P001")) {
            System.out.println(centre);
        }

        System.out.println("\nProducts in the Grocery Category:");
        List<Product> groceryProducts = manager.searchProductsByCategory(Category.GROCERY);
        for (Product product : groceryProducts) {
            System.out.println(product);
        }

        System.out.println("========STOCK REPLENISHMENT========");

        RequestManager requestManager = new RequestManager();
        LocalDateTime now = LocalDateTime.now();
        ReplenishmentRequest request1 = new ReplenishmentRequest("REQ001", "S001", "P001", 100, 20, Priority.URGENT, now, now.plusHours(4), 150);
        ReplenishmentRequest request2 = new ReplenishmentRequest("REQ002", "S002", "P001", 200, 50, Priority.MEDIUM, now, now.plusDays(2), 100);

        requestManager.registerRequest(request1);
        requestManager.registerRequest(request2);

        System.out.println("\nPending requests:");
        for (ReplenishmentRequest request : requestManager.getPendingRequests()) {
            System.out.println(request);
        }

        System.out.println("\nProcessing requests:");
        List<ReplenishmentRequest> processed = requestManager.processRequests("DC001", manager);
        System.out.println("\nRequest processing results:");
        for (ReplenishmentRequest request : processed) {
            System.out.println(request);
            if (request.isFulfilled()) {
                System.out.println("Status: Fully fulfilled.");
            } else {
                System.out.println("Status: Partially fulfilled.");
            }
        }

        System.out.println("\nRequest still pending:" + requestManager.getPendingRequestCount());

        System.out.println("\nSTOCK ALLOCATION AND OPTIMIZATION");
        StockAllocationManager allocationManager = new StockAllocationManager();
        manager.updateStock("P001", "DC001", 500);
        ReplenishmentRequest allocationRequest1 = new ReplenishmentRequest("REQ101", "S001", "P001", 300, 10, Priority.URGENT, now, now.plusHours(4), 180);
        ReplenishmentRequest allocationRequest2 = new ReplenishmentRequest("REQ102", "S002", "P001", 250, 25, Priority.HIGH, now, now.plusDays(1), 150);
        ReplenishmentRequest allocationRequest3 = new ReplenishmentRequest("REQ103", "S003", "P001", 200, 60, Priority.MEDIUM, now, now.plusDays(2), 100);
        List<ReplenishmentRequest> allocationRequests = new java.util.ArrayList<>();
       
        allocationRequests.add(allocationRequest1);
        allocationRequests.add(allocationRequest2);
        allocationRequests.add(allocationRequest3);

        System.out.println("\nRequest before allocation:");
        for (ReplenishmentRequest request : allocationRequests) {
            System.out.println(request);
        }

        List<ReplenishmentRequest> allocationResults = allocationManager.allocateRequests("P001", "DC001", allocationRequests, manager);
        System.out.println("\n======Allocation Results:========");
        for (ReplenishmentRequest request : allocationResults) {
            System.out.println(request);
        }
        System.out.println("\n=========Final Inventory=========");
        System.out.println("DC001 stock: " + manager.getStock("P001", "DC001"));
        System.out.println("S001 stock: " + manager.getStock("P001", "S001"));
        System.out.println("S002 stock: " + manager.getStock("P001", "S002"));
        System.out.println("S003 stock: " + manager.getStock("P001", "S003"));

        System.out.println("===================================");
        System.out.println("==System INITIALISED SUCCESSFULLY==");
        System.out.println("===================================");
    }
}
