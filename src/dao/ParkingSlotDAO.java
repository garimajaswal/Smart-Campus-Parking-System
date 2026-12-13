
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.ParkingSlot;

public class ParkingSlotDAO {

    private Connection connection;

    public ParkingSlotDAO(Connection connection) {
        this.connection = connection;
    }

    // Get all available parking slots
    public ArrayList<ParkingSlot> getAvailableSlots() {

        ArrayList<ParkingSlot> slots = new ArrayList<>();

        String query = "SELECT ps.slot_id, ps.slot_number, " +
                "pl.location_id, ps.vehicle_type, ps.status " +
                "FROM parking_slots ps " +
                "JOIN parking_floors pf ON ps.floor_id = pf.floor_id " +
                "JOIN parking_locations pl ON pf.location_id = pl.location_id " +
                "WHERE ps.status = 'AVAILABLE'";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ParkingSlot slot = new ParkingSlot(
                        rs.getInt("slot_id"),
                        rs.getString("slot_number"),
                        rs.getInt("location_id"),
                        rs.getString("vehicle_type"),
                        rs.getString("status")
                );

                slots.add(slot);
            }

        } catch (SQLException e) {
            System.out.println("Error loading slots: " + e.getMessage());
        }

        return slots;
    }

    // Find an available slot for a particular vehicle type
    public ParkingSlot findAvailableSlot(String vehicleType) {

        String query = "SELECT ps.slot_id, ps.slot_number, " +
                "pl.location_id, ps.vehicle_type, ps.status " +
                "FROM parking_slots ps " +
                "JOIN parking_floors pf ON ps.floor_id = pf.floor_id " +
                "JOIN parking_locations pl ON pf.location_id = pl.location_id " +
                "WHERE ps.status = 'AVAILABLE' " +
                "AND ps.vehicle_type = ? LIMIT 1";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, vehicleType);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new ParkingSlot(
                        rs.getInt("slot_id"),
                        rs.getString("slot_number"),
                        rs.getInt("location_id"),
                        rs.getString("vehicle_type"),
                        rs.getString("status")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error finding slot: " + e.getMessage());
        }

        return null;
    }

    // Update slot status
    public boolean updateSlotStatus(int slotId, String status) {

        String query = "UPDATE parking_slots SET status = ? WHERE slot_id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, slotId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error updating slot: " + e.getMessage());
            return false;
        }
    }

    // Find parking slot using ticket ID
    public ParkingSlot findSlotByActiveTicket(int ticketId) {

        String query = "SELECT ps.slot_id, ps.slot_number, " +
                "pl.location_id, ps.vehicle_type, ps.status " +
                "FROM parking_slots ps " +
                "JOIN parking_floors pf ON ps.floor_id = pf.floor_id " +
                "JOIN parking_locations pl ON pf.location_id = pl.location_id " +
                "JOIN parking_tickets pt ON ps.slot_id = pt.slot_id " +
                "WHERE pt.ticket_id = ? AND pt.status = 'ACTIVE'";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, ticketId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new ParkingSlot(
                        rs.getInt("slot_id"),
                        rs.getString("slot_number"),
                        rs.getInt("location_id"),
                        rs.getString("vehicle_type"),
                        rs.getString("status")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error finding parking location: " + e.getMessage());
        }

        return null;
    }
}
