
package model;

public class ParkingLocation {

    private int locationId;
    private int floorId;
    private String zoneName;
    private String description;

    public ParkingLocation(int locationId, int floorId,
                           String zoneName, String description) {

        this.locationId = locationId;
        this.floorId = floorId;
        this.zoneName = zoneName;
        this.description = description;
    }

    public int getLocationId() {
        return locationId;
    }

    public int getFloorId() {
        return floorId;
    }

    public String getZoneName() {
        return zoneName;
    }

    public String getDescription() {
        return description;
    }

    public void displayLocation() {
        System.out.println("Location ID: " + locationId);
        System.out.println("Floor ID: " + floorId);
        System.out.println("Zone: " + zoneName);
        System.out.println("Description: " + description);
    }
}
