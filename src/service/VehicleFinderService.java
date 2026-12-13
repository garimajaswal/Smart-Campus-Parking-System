
package service;

import dao.VehicleDAO;
import dao.ParkingTicketDAO;
import dao.ParkingSlotDAO;

import model.Vehicle;
import model.ParkingSlot;

public class VehicleFinderService {

    private VehicleDAO vehicleDAO;
    private ParkingTicketDAO ticketDAO;
    private ParkingSlotDAO slotDAO;

    public VehicleFinderService(VehicleDAO vehicleDAO,
                                ParkingTicketDAO ticketDAO,
                                ParkingSlotDAO slotDAO) {

        this.vehicleDAO = vehicleDAO;
        this.ticketDAO = ticketDAO;
        this.slotDAO = slotDAO;
    }

    // Find the current parking location of a vehicle
    public void findVehicleLocation(String registrationNumber) {
        if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
    System.out.println("Please enter a valid registration number!");
    return;
}

registrationNumber = registrationNumber.trim().toUpperCase();

        Vehicle vehicle = vehicleDAO.findVehicle(registrationNumber);

        if (vehicle == null) {
            System.out.println("Vehicle not found!");
            return;
        }

        int ticketId = ticketDAO.findActiveTicket(vehicle.getVehicleId());

        if (ticketId == -1) {
            System.out.println("This vehicle is not currently parked.");
            return;
        }

        ParkingSlot slot = slotDAO.findSlotByActiveTicket(ticketId);

        if (slot == null) {
            System.out.println("Parking location not found!");
            return;
        }

        System.out.println("\n===== VEHICLE LOCATION =====");
        System.out.println("Registration: " + vehicle.getRegistrationNumber());
        System.out.println("Vehicle Type: " + vehicle.getVehicleType());
        System.out.println("Slot Number: " + slot.getSlotNumber());
        System.out.println("Location ID: " + slot.getLocationId());
        System.out.println("============================");
    }
}
