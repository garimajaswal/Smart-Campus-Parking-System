
package util;

public class InputValidator {

    public static boolean isValidEmail(String email) {

    if (email == null || email.trim().isEmpty()) {
        return false;
    }

    return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
}

    // Check whether password is valid
    public static boolean isValidPassword(String password) {

        return password != null && password.length() >= 6;
    }

    // Check whether vehicle type is valid
    public static boolean isValidVehicleType(String vehicleType) {

    if (vehicleType == null) {
        return false;
    }

    vehicleType = vehicleType.trim();

    return vehicleType.equalsIgnoreCase("CAR")
            || vehicleType.equalsIgnoreCase("BIKE")
            || vehicleType.equalsIgnoreCase("TRUCK");
}

    // Check whether registration number is empty
    public static boolean isValidRegistration(String registrationNumber) {

        return registrationNumber != null
                && !registrationNumber.trim().isEmpty();
    }
}
