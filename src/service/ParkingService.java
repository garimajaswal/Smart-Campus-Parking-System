
package service;

import dao.ParkingSlotDAO;
import model.ParkingSlot;

import java.util.ArrayList;

public class ParkingService {

    private ParkingSlotDAO parkingSlotDAO;

    public ParkingService(ParkingSlotDAO parkingSlotDAO) {
        this.parkingSlotDAO = parkingSlotDAO;
    }

    // Display all available parking slots
    public void showAvailableSlots() {

        ArrayList<ParkingSlot> slots = parkingSlotDAO.getAvailableSlots();

        if (slots.isEmpty()) {
            System.out.println("No parking slots available!");
            return;
        }

        System.out.println("\n===== AVAILABLE PARKING SLOTS =====");

        for (ParkingSlot slot : slots) {
            slot.displaySlot();
            System.out.println("----------------------");
        }
    }

    // Check whether a suitable slot is available
public ParkingSlot checkAvailability(String vehicleType) {

    if (vehicleType == null || vehicleType.trim().isEmpty()) {
        System.out.println("Invalid vehicle type!");
        return null;
    }

    vehicleType = vehicleType.trim().toUpperCase();

    ParkingSlot slot = parkingSlotDAO.findAvailableSlot(vehicleType);

    if (slot == null) {
        System.out.println("No suitable parking slot available!");
    } else {
        System.out.println("Parking slot found: " + slot.getSlotNumber());
    }

    return slot;
}
}
