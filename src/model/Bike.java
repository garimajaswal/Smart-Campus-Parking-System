
package model;

public class Bike extends Vehicle {

    public Bike(int vehicleId, int userId,
                String registrationNumber, String vehicleModel) {

        super(vehicleId, userId, registrationNumber, vehicleModel);
    }

    @Override
    public String getVehicleType() {
        return "BIKE";
    }
}
