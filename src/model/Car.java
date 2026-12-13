
package model;

public class Car extends Vehicle {

    public Car(int vehicleId, int userId,
               String registrationNumber, String vehicleModel) {

        super(vehicleId, userId, registrationNumber, vehicleModel);
    }

    @Override
    public String getVehicleType() {
        return "CAR";
    }
}
