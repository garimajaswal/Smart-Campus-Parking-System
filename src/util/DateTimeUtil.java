
package util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeUtil {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    // Get current date and time
    public static LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }

    // Format date and time for display
    public static String formatDateTime(LocalDateTime dateTime) {

    if (dateTime == null) {
        return "Date and time not available";
    }

    return dateTime.format(FORMATTER);
}

    // Display current date and time
    public static void displayCurrentDateTime() {

        LocalDateTime currentTime = getCurrentDateTime();

        System.out.println("Current Date and Time: "
                + formatDateTime(currentTime));
    }
}
