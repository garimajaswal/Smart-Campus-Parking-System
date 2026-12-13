
package model;

public class ParkingSlot {

    private int slotId;
    private String slotNumber;
    private int locationId;
    private String vehicleType;
    private String status;

    public ParkingSlot(int slotId, String slotNumber,
                       int locationId, String vehicleType, String status) {

        this.slotId = slotId;
        this.slotNumber = slotNumber;
        this.locationId = locationId;
        this.vehicleType = vehicleType;
        this.status = status;
    }

    public int getSlotId() {
        return slotId;
    }

    public String getSlotNumber() {
        return slotNumber;
    }

    public int getLocationId() {
        return locationId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displaySlot() {
        System.out.println("Slot ID: " + slotId);
        System.out.println("Slot Number: " + slotNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Status: " + status);
    }
}
