package retail;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StockAllocationManager {
    private final Comparator<ReplenishmentRequest> allocationComparator = Comparator.comparingInt(
            (ReplenishmentRequest r) -> r.getPriority().ordinal())
            .thenComparingInt(ReplenishmentRequest::getCurrentStock)
            .thenComparing(Comparator.comparingInt(ReplenishmentRequest::getExpectedDemand).reversed())
            .thenComparing(ReplenishmentRequest::getDeadline)
            .thenComparing(ReplenishmentRequest::getRequestDate);
    
    public List<ReplenishmentRequest> allocateRequests(String productId, String centreId, List<ReplenishmentRequest> requests, InventoryManager inventory) {
        if (productId == null || productId.isBlank()
            || centreId == null || centreId.isBlank()
            || requests == null || inventory == null) {
            throw new IllegalArgumentException("Allocation details cannot be empty.");
        }
        List<ReplenishmentRequest> eligibleRequests = new ArrayList<>();
        for (ReplenishmentRequest request : requests) {
            if (request != null 
                && request.getProductId().equals(productId) 
                && !request.isFulfilled()) {eligibleRequests.add(request);}
            }
        
        
        eligibleRequests.sort(allocationComparator);
        List<ReplenishmentRequest> processedRequests = new ArrayList<>();
        int availableStock = inventory.getStock(productId, centreId);

        System.out.println("\nStarting stock allocation...");
        System.out.println("Available stock: " + availableStock);

        for (ReplenishmentRequest request : eligibleRequests) {
            if (availableStock <= 0) {
                System.out.println("No stock remaining.");
                break;
            }
            int remainingQuantity = request.getRemainingQuantity();
            int quantityToAllocate = Math.min(remainingQuantity, availableStock);
            int storeStock = inventory.getStock(productId, request.getStoreId());
            int newcentreStock = availableStock - quantityToAllocate;
            int newStoreStock;

            try {
                newStoreStock = Math.addExact(storeStock, quantityToAllocate);
            } catch (ArithmeticException e) {
                System.out.println("Stock quantity is too large for request " + request.getRequestId());
                continue;
            }
            boolean centreUpdated = inventory.updateStock(productId, centreId, newcentreStock);
            if (!centreUpdated) {
                System.out.println("Could not update at distribution centre  stock.");
                continue;
            }
            boolean storeUpdated = inventory.updateStock(productId, request.getStoreId(), newStoreStock);
            if (!storeUpdated) {
                inventory.updateStock(productId, centreId, availableStock); // Rollback centre stock
                System.out.println(" Store update failed for request " + request.getRequestId());
                continue;
            }
            request.setAllocatedQuantity(request.getAllocatedQuantity() + quantityToAllocate);
            availableStock = newcentreStock;
            processedRequests.add(request);
            System.out.println(request.getRequestId() + " received " + quantityToAllocate + " units.");
            if (request.isFulfilled()) {
                System.out.println("Status: Fully fulfilled.");
            } else {
                System.out.println("Status: Partially fulfilled. Remaining: " + request.getRemainingQuantity());
            }
        }
        System.out.println("Stock remaining at distribution centre: " + availableStock);
        return processedRequests;
    }
}
