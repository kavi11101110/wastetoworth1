import java.sql.*;
import java.util.Scanner;

public class ScheduleManager {

    Scanner sc = new Scanner(System.in);

    // Add schedule for a specific username
    public void addSchedule(String username) {
        System.out.println("\n--- Add New Collection Schedule ---");
        System.out.print("Enter collection date (YYYY-MM-DD): ");
        String date = sc.nextLine();
        System.out.print("Enter collection location: ");
        String location = sc.nextLine();
        System.out.print("Enter description/task: ");
        String task = sc.nextLine();

        String query = "INSERT INTO schedules (username, schedule_date, location, task) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, username);
            stmt.setString(2, date);
            stmt.setString(3, location);
            stmt.setString(4, task);
            stmt.executeUpdate();

            System.out.println("✅ Schedule added successfully for " + username);

        } catch (SQLException e) {
            System.out.println("❌ Failed to add schedule: " + e.getMessage());
        }
    }

    // Show schedules only for the current user
    public void showSchedules(String username) {
        String query = "SELECT id, schedule_date, location, task, created_at FROM schedules WHERE username = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            System.out.println("\n--- " + username + "'s Collection Schedules ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("id") + ". " +
                                "📅 Date: " + rs.getString("schedule_date") +
                                " | 📍 Location: " + rs.getString("location") +
                                " | 📝 Task: " + rs.getString("task") +
                                " | ⏱ Added: " + rs.getString("created_at")
                );
            }

            if (!found) {
                System.out.println("No schedules found.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to load schedules: " + e.getMessage());
        }
    }
}
