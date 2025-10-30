public class PickupRequest implements Comparable<PickupRequest> {
    private int id;
    private String username;
    private String category;
    private String location;
    private double weight;
    private double estimatedValue;
    private String status;

    public PickupRequest(String username, String category, String location, double weight, double estimatedValue) {
        this.username = username;
        this.category = category;
        this.location = location;
        this.weight = weight;
        this.estimatedValue = estimatedValue;
        this.status = "Pending";
    }

    public String getUsername() { return username; }
    public String getCategory() { return category; }
    public String getLocation() { return location; }
    public double getWeight() { return weight; }
    public double getEstimatedValue() { return estimatedValue; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public int compareTo(PickupRequest o) {
        return Double.compare(o.weight, this.weight); // heavier first
    }
}
