
package model;

public class Truck extends Vehicle {

    public Truck(int vehicleId, int userId,
                 String registrationNumber, String vehicleModel) {

        super(vehicleId, userId, registrationNumber, vehicleModel);
    }

    @Override
    public String getVehicleType() {
        return "TRUCK";
    }
}
