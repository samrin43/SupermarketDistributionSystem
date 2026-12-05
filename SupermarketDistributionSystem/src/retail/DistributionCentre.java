package retail;

public class DistributionCentre {
    private String centreId;
    private String centreName;
    private String location;

    public DistributionCentre(String centreId, String centreName, String location) {
        if (centreId == null || centreId.isBlank() || centreName == null || centreName.isBlank()) {
            throw new IllegalArgumentException("Centre ID and name are required.");
        }
        this.centreId = centreId;
        this.centreName = centreName;
        this.location = location;
    }

    // Getters and setters
    public String getCentreId() {
        return centreId;
    }

    public String getCentreName() {
        return centreName;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return "Centre ID: " + centreId 
                + ", Name: " + centreName 
                + ", Location: " + location;
    }
}
