
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReportDAO {

    private Connection connection;

    public ReportDAO(Connection connection) {
        this.connection = connection;
    }

    // Get total number of parking slots
    public int getTotalSlots() {

        String query = "SELECT COUNT(*) FROM parking_slots";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error getting total slots: " + e.getMessage());
        }

        return 0;
    }

    // Get occupied parking slots
    public int getOccupiedSlots() {

        String query = "SELECT COUNT(*) FROM parking_slots WHERE status = 'OCCUPIED'";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error getting occupied slots: " + e.getMessage());
        }

        return 0;
    }

    // Get available parking slots
    public int getAvailableSlots() {

        String query = "SELECT COUNT(*) FROM parking_slots WHERE status = 'AVAILABLE'";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error getting available slots: " + e.getMessage());
        }

        return 0;
    }

    // Get total completed parking sessions
    public int getCompletedSessions() {

        String query = "SELECT COUNT(*) FROM parking_tickets WHERE status = 'COMPLETED'";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error getting completed sessions: " + e.getMessage());
        }

        return 0;
    }

    // Display parking report
    public void displayReport() {

        System.out.println("\n========== PARKING REPORT ==========");

        System.out.println("Total Slots: " + getTotalSlots());
        System.out.println("Occupied Slots: " + getOccupiedSlots());
        System.out.println("Available Slots: " + getAvailableSlots());
        System.out.println("Completed Sessions: " + getCompletedSessions());

        System.out.println("====================================");
    }
}
