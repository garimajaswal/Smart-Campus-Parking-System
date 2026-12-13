
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import java.util.ArrayList;
import java.util.List;


import model.ParkingTicket;

public class ParkingTicketDAO {

    private Connection connection;

    public ParkingTicketDAO(Connection connection) {
        this.connection = connection;
    }

    // Create a parking ticket when a vehicle enters
    public boolean createTicket(ParkingTicket ticket) {

        String query = "INSERT INTO parking_tickets " +
                "(user_id, vehicle_id, slot_id, entry_time, status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, ticket.getUserId());
            ps.setInt(2, ticket.getVehicleId());
            ps.setInt(3, ticket.getSlotId());
            ps.setTimestamp(4, Timestamp.valueOf(ticket.getEntryTime()));
            ps.setString(5, ticket.getStatus());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error creating ticket: " + e.getMessage());
            return false;
        }
    }

    // Close a ticket when a vehicle exits
    public boolean closeTicket(int ticketId, LocalDateTime exitTime,
                               long durationMinutes, double parkingCharge) {

        String query = "UPDATE parking_tickets SET exit_time = ?, " +
                "duration_minutes = ?, parking_charge = ?, status = 'COMPLETED' " +
                "WHERE ticket_id = ? AND status = 'ACTIVE'";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setTimestamp(1, Timestamp.valueOf(exitTime));
            ps.setLong(2, durationMinutes);
            ps.setDouble(3, parkingCharge);
            ps.setInt(4, ticketId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error closing ticket: " + e.getMessage());
            return false;
        }
    }

    // Find an active ticket for a vehicle
    public int findActiveTicket(int vehicleId) {

        String query = "SELECT ticket_id FROM parking_tickets " +
                "WHERE vehicle_id = ? AND status = 'ACTIVE'";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, vehicleId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("ticket_id");
            }

        } catch (SQLException e) {
            System.out.println("Error finding ticket: " + e.getMessage());
        }

        return -1;
    }

    // Get the entry time of a parking ticket
    public LocalDateTime getEntryTime(int ticketId) {

        String query = "SELECT entry_time FROM parking_tickets WHERE ticket_id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, ticketId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

    Timestamp timestamp = rs.getTimestamp("entry_time");

    if (timestamp != null) {
        return timestamp.toLocalDateTime();
    }
}

        } catch (SQLException e) {
            System.out.println("Error getting entry time: " + e.getMessage());
        }

        return null;
    }

public List<ParkingTicket> getParkingHistory(int userId) {

    List<ParkingTicket> history = new ArrayList<>();

    String query = "SELECT * FROM parking_tickets WHERE user_id = ? ORDER BY entry_time DESC";

    try {
        PreparedStatement ps = connection.prepareStatement(query);
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Timestamp entry = rs.getTimestamp("entry_time");
            Timestamp exit = rs.getTimestamp("exit_time");

            ParkingTicket ticket = new ParkingTicket(
                rs.getInt("ticket_id"),
                rs.getInt("user_id"),
                rs.getInt("vehicle_id"),
                rs.getInt("slot_id"),
                entry != null ? entry.toLocalDateTime() : null,
                exit != null ? exit.toLocalDateTime() : null,
                rs.getLong("duration_minutes"),
                rs.getDouble("parking_charge"),
                rs.getString("status")
            );

            history.add(ticket);
        }

    } catch (SQLException e) {
        System.out.println("Error fetching parking history: " + e.getMessage());
    }

    return history;
}

}
