
package service;

import dao.VehicleDAO;
import model.Vehicle;
import model.Car;
import model.Bike;
import model.Truck;

public class VehicleService {

    private VehicleDAO vehicleDAO;

    public VehicleService(VehicleDAO vehicleDAO) {
        this.vehicleDAO = vehicleDAO;
    }

    // Register a vehicle
    public boolean registerVehicle(int vehicleId, int userId,
                                   String registrationNumber,
                                   String vehicleModel, String vehicleType) {

        if (registrationNumber == null || registrationNumber.isEmpty() ||
            vehicleModel == null || vehicleModel.isEmpty()) {

            System.out.println("Vehicle details cannot be empty.");
            return false;
        }

        Vehicle vehicle;

        if (vehicleType.equalsIgnoreCase("CAR")) {
            vehicle = new Car(vehicleId, userId, registrationNumber, vehicleModel);
        }
        else if (vehicleType.equalsIgnoreCase("BIKE")) {
            vehicle = new Bike(vehicleId, userId, registrationNumber, vehicleModel);
        }
        else if (vehicleType.equalsIgnoreCase("TRUCK")) {
            vehicle = new Truck(vehicleId, userId, registrationNumber, vehicleModel);
        }
        else {
            System.out.println("Invalid vehicle type!");
            return false;
        }

        return vehicleDAO.addVehicle(vehicle);
    }

    // Search for a vehicle
    public Vehicle searchVehicle(String registrationNumber) {

        if (registrationNumber == null || registrationNumber.isEmpty()) {
            System.out.println("Enter a registration number.");
            return null;
        }

        return vehicleDAO.findVehicle(registrationNumber);
    }
}
