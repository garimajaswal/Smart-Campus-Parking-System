
package model;

public abstract class Vehicle {

    private int vehicleId;
    private int userId;
    private String registrationNumber;
    private String vehicleModel;

    public Vehicle(int vehicleId, int userId,
                   String registrationNumber, String vehicleModel) {

        this.vehicleId = vehicleId;
        this.userId = userId;
        this.registrationNumber = registrationNumber;
        this.vehicleModel = vehicleModel;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public int getUserId() {
        return userId;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public abstract String getVehicleType();

    public void displayVehicle() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Model: " + vehicleModel);
        System.out.println("Type: " + getVehicleType());
    }
}
