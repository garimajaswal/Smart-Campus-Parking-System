
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Vehicle;
import model.Car;
import model.Bike;
import model.Truck;

public class VehicleDAO {

    private Connection connection;

    public VehicleDAO(Connection connection) {
        this.connection = connection;
    }

    // Register a new vehicle
    public boolean addVehicle(Vehicle vehicle) {

        String query = "INSERT INTO vehicles " +
                "(user_id, registration_number, vehicle_type, vehicle_model) " +
                "VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, vehicle.getUserId());
            ps.setString(2, vehicle.getRegistrationNumber());
            ps.setString(3, vehicle.getVehicleType());
            ps.setString(4, vehicle.getVehicleModel());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error registering vehicle: " + e.getMessage());
            return false;
        }
    }

    // Find vehicle using registration number
    public Vehicle findVehicle(String registrationNumber) {

        String query = "SELECT * FROM vehicles WHERE registration_number = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, registrationNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int vehicleId = rs.getInt("vehicle_id");
                int userId = rs.getInt("user_id");
                String type = rs.getString("vehicle_type");
                String model = rs.getString("vehicle_model");

                if (type.equalsIgnoreCase("CAR")) {
                    return new Car(vehicleId, userId,
        rs.getString("registration_number"), model);
                }

                if (type.equalsIgnoreCase("BIKE")) {
                    return new Bike(vehicleId, userId,
        rs.getString("registration_number"), model);
                }

                if (type.equalsIgnoreCase("TRUCK")) {
                    return new Truck(vehicleId, userId,
        rs.getString("registration_number"), model);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error finding vehicle: " + e.getMessage());
        }

        return null;
    }
}
