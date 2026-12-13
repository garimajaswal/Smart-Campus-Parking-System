package service;

import java.time.Duration;
import java.time.LocalDateTime;

public class DurationService {

    private static final double RATE_PER_HOUR = 20.0;

    // Calculate parking duration in minutes
    public long calculateDuration(LocalDateTime entryTime,
                                  LocalDateTime exitTime) {

        if (entryTime == null || exitTime == null ||
                exitTime.isBefore(entryTime)) {
            return -1;
        }

        return Duration.between(entryTime, exitTime).toMinutes();
    }

    // Calculate parking charges
    public double calculateCharge(long durationMinutes) {

        if (durationMinutes < 0) {
            return 0;
        }

        long hours = (long) Math.ceil(durationMinutes / 60.0);

        return hours * RATE_PER_HOUR;
    }

    // Display parking duration and charge
    public void displayParkingBill(long durationMinutes,
                                   double parkingCharge) {

        long hours = durationMinutes / 60;
        long minutes = durationMinutes % 60;

        System.out.println("\n========== PARKING BILL ==========");
        System.out.println("Duration: " + hours + " hours " + minutes + " minutes");
        System.out.println("Rate: Rs. " + RATE_PER_HOUR + " per hour");
        System.out.println("Total Amount: Rs. " + parkingCharge);
        System.out.println("==================================");
    }
}