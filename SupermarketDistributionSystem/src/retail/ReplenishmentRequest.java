package retail;
import java.time.LocalDateTime;

public class ReplenishmentRequest {

    private String requestId;
    private String storeId;
    private String productId;

    private int requestedQuantity;
    private int currentStock;
    
    private Priority priority;

    private LocalDateTime requestDate; // Hour of the day (0-23) when the request was made
    private LocalDateTime deadline; // Time when the request was made

    private int expectedDemand; 
    private int allocatedQuantity; 

    public ReplenishmentRequest(String requestId, String storeId, 
        String productId, int requestedQuantity, 
        int currentStock, Priority priority, 
        LocalDateTime requestDate, LocalDateTime deadline, int expectedDemand) {

        if (requestId == null || requestId.isBlank() 
            || storeId == null || storeId.isBlank() || productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("IDs cannot be empty.");
        }
        
        if (requestedQuantity <= 0 || currentStock < 0 || expectedDemand <= 0) {
            throw new IllegalArgumentException("Invalid stock or quantity.");
        }

        if (priority == null || requestDate == null || deadline == null) {
            throw new IllegalArgumentException("Request details cannot be null.");
        }
        if (deadline.isBefore(requestDate)) {
            throw new IllegalArgumentException("Deadline cannot be before the request date.");
        }
        
        this.requestId = requestId;
        this.storeId = storeId;
        this.productId = productId;
        this.requestedQuantity = requestedQuantity;
        this.currentStock = currentStock;
        this.priority = priority;
        this.requestDate = requestDate;
        this.deadline = deadline;
        this.expectedDemand = expectedDemand;
        this.allocatedQuantity = 0;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getStoreId() {
        return storeId;
    }

    public String getProductId() {
        return productId;
    }

    public int getRequestedQuantity() {
        return requestedQuantity;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    public Priority getPriority() {
        return priority;
    }

    public LocalDateTime getRequestDate() {
        return requestDate;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public int getExpectedDemand() {
        return expectedDemand;
    }

    public int getAllocatedQuantity() {
        return allocatedQuantity;
    }

    public int getRemainingQuantity() {
        return requestedQuantity - allocatedQuantity;
    }

    public void setAllocatedQuantity(int quantity) {
        if (quantity < 0 || quantity > requestedQuantity) {
            throw new IllegalArgumentException("Invalid allocated quantity.");
        }
        allocatedQuantity = quantity;
    }

    public boolean isFulfilled() {
        return allocatedQuantity == requestedQuantity;
    }

    @Override
    public String toString() {
        return "RequestID: " + requestId +
                ", Store: " + storeId +
                ", Product: " + productId +
                ", Requested: " + requestedQuantity +
                ", Allocated: " + allocatedQuantity +
                ", priority: " + priority +
                ", Expected Demand: " + expectedDemand +
                ", Deadline: " + deadline;
    }
}
