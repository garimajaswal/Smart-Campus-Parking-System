
package model;

import java.time.LocalDateTime;

public class ParkingTicket {

    private int ticketId;
    private int userId;
    private int vehicleId;
    private int slotId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private long durationMinutes;
    private double parkingCharge;
    private String status;

    public ParkingTicket(int ticketId, int userId, int vehicleId,
                         int slotId, LocalDateTime entryTime,
                         LocalDateTime exitTime, long durationMinutes,
                         double parkingCharge, String status) {

        this.ticketId = ticketId;
        this.userId = userId;
        this.vehicleId = vehicleId;
        this.slotId = slotId;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.durationMinutes = durationMinutes;
        this.parkingCharge = parkingCharge;
        this.status = status;
    }

    public int getTicketId() {
        return ticketId;
    }

    public int getUserId() {
        return userId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public int getSlotId() {
        return slotId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public long getDurationMinutes() {
        return durationMinutes;
    }

    public double getParkingCharge() {
        return parkingCharge;
    }

    public String getStatus() {
        return status;
    }

    public void displayTicket() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("User ID: " + userId);
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Slot ID: " + slotId);
        System.out.println("Entry Time: " + entryTime);
        System.out.println("Exit Time: " + exitTime);
        System.out.println("Duration: " + durationMinutes + " minutes");
        System.out.println("Parking Charge: Rs. " + parkingCharge);
        System.out.println("Status: " + status);
    }
}
