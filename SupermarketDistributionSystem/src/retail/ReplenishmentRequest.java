package retail;
import java.time.LocalDateTime;

public class ReplenishmentRequest {

    private String requestID;
    private String storeID;
    private String productID;

    private int requestedQuantity;
    private int currentStock;
    
    private Priority priority;

    private LocalDateTime requestDate; // Hour of the day (0-23) when the request was made
    private LocalDateTime deadline; // Time when the request was made

    private int expectedDemand; 
    private int allocatedQuantity; 

    public ReplenishmentRequest(String requestID, String storeID, 
        String productID, int requestedQuantity, 
        int currentStock, Priority priority, 
        LocalDateTime requestDate, LocalDateTime deadline, int expectedDemand) {

        if (requestID == null || requestID.isBlank() 
            || storeID == null || storeID.isBlank() || productID == null || productID.isBlank()) {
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
        
        this.requestID = requestID;
        this.storeID = storeID;
        this.productID = productID;
        this.requestedQuantity = requestedQuantity;
        this.currentStock = currentStock;
        this.priority = priority;
        this.requestDate = requestDate;
        this.deadline = deadline;
        this.expectedDemand = expectedDemand;
        this.allocatedQuantity = 0;
    }

    public String getRequestID() {
        return requestID;
    }

    public String getStoreID() {
        return storeID;
    }

    public String getProductID() {
        return productID;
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
        return "RequestID: " + requestID +
                ", Store: " + storeID +
                ", Product: " + productID +
                ", Requested: " + requestedQuantity +
                ", Allocated: " + allocatedQuantity +
                ", priority: " + priority +
                ", Expected Demand: " + expectedDemand +
                ", Deadline: " + deadline;
    }
}
