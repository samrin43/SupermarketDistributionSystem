package retail;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;


public class RequestManager {

    private final Comparator<ReplenishmentRequest> requestComparator = Comparator.comparingInt(
        (ReplenishmentRequest r) -> r.getPriority().ordinal())
        .thenComparing(ReplenishmentRequest::getDeadline)
        .thenComparing(Comparator.comparingInt(ReplenishmentRequest::getExpectedDemand).reversed())
        .thenComparing(ReplenishmentRequest::getRequestDate);

    private final PriorityQueue<ReplenishmentRequest> pendingRequests = new PriorityQueue<>(requestComparator);
    private final Set<String> requestIds = new HashSet<>();

    public boolean registerRequest(ReplenishmentRequest request) {
        if (request == null) {
            return false;
        }
        if (requestIds.contains(request.getRequestID())) {
            System.out.println("Request ID already exists.");
            return false; // Duplicate request ID
        }
        pendingRequests.offer(request);
        requestIds.add(request.getRequestID());

        System.out.println("Request registered successfully.");
        return true;
    }

    public List<ReplenishmentRequest> getPendingRequests() {
        List<ReplenishmentRequest> requests = new ArrayList<>(pendingRequests);
        requests.sort(requestComparator);
        return requests;
    }

    public List<ReplenishmentRequest> processRequests(String centreID, InventoryManager inventory) {
        List<ReplenishmentRequest> processedRequests = new ArrayList<>();
        if (centreID == null || centreID.isBlank() || inventory == null) {
            throw new IllegalArgumentException("Centre ID and Inventory Manager are required.");
        }

        int numberOfRequests = pendingRequests.size();
        for (int i = 0; i < numberOfRequests; i++) {
            ReplenishmentRequest request = pendingRequests.poll();
            if (request == null) {
                break; // No more requests to process
            }

            int remaining = request.getRemainingQuantity();
            int availableStock = inventory.getStock(request.getProductID(), centreID);
            int quantityToAllocate = Math.min(remaining, availableStock);

            if (quantityToAllocate > 0) {
                int newCentreStock = availableStock - quantityToAllocate;
                int currentStoreStock = inventory.getStock(request.getProductID(), request.getStoreID());
                int newStoreStock = currentStoreStock + quantityToAllocate;

                boolean centreUpdated = inventory.updateStock(request.getProductID(), centreID, newCentreStock);
                boolean storeUpdated = inventory.updateStock(request.getProductID(), request.getStoreID(), newStoreStock);
                if (centreUpdated && storeUpdated) {
                    request.setAllocatedQuantity(request.getAllocatedQuantity() + quantityToAllocate);
                }else {
                    System.out.println("Stock update  failed for request " + request.getRequestID());
                }
            }
            
            processedRequests.add(request);
            if (request.isFulfilled()) {
                System.out.println("Request " + request.getRequestID() + "fully fulfilled.");
            }else {
                System.out.println("Request " + request.getRequestID() + " partially fulfilled. Remaining: " + request.getRemainingQuantity());
                pendingRequests.offer(request); // Re-add to the queue for future processing
            }
        }

        return processedRequests;
    }

    public int getPendingRequestCount() {
        return pendingRequests.size();
    }
    
}
