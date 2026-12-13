
package util;

import java.util.UUID;

public class IDGenerator {

    // Generate User ID
    public static String generateUserID() {
        return "USR" + UUID.randomUUID().toString().substring(0, 6);
    }

    // Generate Vehicle ID
    public static String generateVehicleID() {
        return "VEH" + UUID.randomUUID().toString().substring(0, 6);
    }

    // Generate Ticket ID
    public static String generateTicketID() {
        return "TKT" + UUID.randomUUID().toString().substring(0, 6);
    }

    // Generate Parking Slot ID
    public static String generateSlotID() {
        return "SLT" + UUID.randomUUID().toString().substring(0, 6);
    }
}
