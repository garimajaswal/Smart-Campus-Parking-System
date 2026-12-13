
package service;

import dao.ParkingSlotDAO;
import dao.ParkingTicketDAO;

import model.Vehicle;
import model.ParkingSlot;
import model.ParkingTicket;

import java.time.LocalDateTime;

public class AllocationService {

    private ParkingSlotDAO slotDAO;
    private ParkingTicketDAO ticketDAO;

    public AllocationService(ParkingSlotDAO slotDAO,
                             ParkingTicketDAO ticketDAO) {

        this.slotDAO = slotDAO;
        this.ticketDAO = ticketDAO;
    }

    public boolean allocateParking(Vehicle vehicle, ParkingSlot slot) {

    if (vehicle == null || slot == null) {
        System.out.println("Invalid vehicle or parking slot!");
        return false;
    }

    if (!slot.getStatus().equalsIgnoreCase("AVAILABLE")) {
        System.out.println("This parking slot is already occupied!");
        return false;
    }

    if (!vehicle.getVehicleType().equalsIgnoreCase(slot.getVehicleType())) {
        System.out.println("Vehicle type does not match the slot!");
        return false;
    }

        // Mark the slot as occupied
        boolean updated = slotDAO.updateSlotStatus(
                slot.getSlotId(), "OCCUPIED"
        );

        if (!updated) {
            System.out.println("Could not allocate parking slot!");
            return false;
        }

        // Create a parking ticket
        ParkingTicket ticket = new ParkingTicket(
                0,
                vehicle.getUserId(),
                vehicle.getVehicleId(),
                slot.getSlotId(),
                LocalDateTime.now(),
                null,
                0,
                0.0,
                "ACTIVE"
        );

        boolean ticketCreated = ticketDAO.createTicket(ticket);

        if (!ticketCreated) {
            // Make the slot available again if ticket creation fails
            slotDAO.updateSlotStatus(slot.getSlotId(), "AVAILABLE");

            System.out.println("Ticket creation failed!");
            return false;
        }

        System.out.println("Parking allocated successfully!");
        System.out.println("Slot Number: " + slot.getSlotNumber());

        return true;
    }
}
