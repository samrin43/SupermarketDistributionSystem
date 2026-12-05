package retail;

public class Supplier {
    private String supplierId;
    private String supplierName;
    private String contactNumber;

    public Supplier(String supplierId, String supplierName, String contactNumber) {
        if (supplierId == null || supplierId.isBlank() || supplierName == null || supplierName.isBlank()) {
            throw new IllegalArgumentException("Supplier ID and name are required.");
        }
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.contactNumber = contactNumber;
    }

    // Getters and setters
    public String getSupplierId() {
        return supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    @Override
    public String toString() {
        return "Supplier ID: " + supplierId 
                + ", Name: " + supplierName 
                + ", Contact: " + contactNumber;
    }
}
