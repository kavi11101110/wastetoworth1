import java.sql.*;
import java.util.PriorityQueue;

public class PickupService {
    private PriorityQueue<PickupRequest> queue = new PriorityQueue<>();

    public boolean add(PickupRequest req) {
        queue.add(req);
        String query = "INSERT INTO pickup_requests (username, category, location, weight, estimated_value, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, req.getUsername());
            stmt.setString(2, req.getCategory());
            stmt.setString(3, req.getLocation());
            stmt.setDouble(4, req.getWeight());
            stmt.setDouble(5, req.getEstimatedValue());
            stmt.setString(6, req.getStatus());
            stmt.executeUpdate();

            System.out.println("✅ Pickup request added!");
            return true;
        } catch (SQLException e) {
            System.out.println("❌ Failed to add request: " + e.getMessage());
            return false;
        }
    }

    public void viewRequests() {
        String query = "SELECT * FROM pickup_requests";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n--- Pickup Requests ---");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " +
                        rs.getString("username") + " | " +
                        rs.getString("category") + " | " +
                        rs.getString("location") + " | " +
                        rs.getDouble("weight") + "kg | " +
                        rs.getString("status"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error showing requests: " + e.getMessage());
        }
    }

    public void acceptRequest(int id) {
        String query = "UPDATE pickup_requests SET status='Accepted' WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0)
                System.out.println("✅ Request accepted!");
            else
                System.out.println("❌ Invalid request ID!");
        } catch (SQLException e) {
            System.out.println("❌ Error accepting: " + e.getMessage());
        }
    }
}
