
package ui;

import java.util.Scanner;

public class ConsoleUI {

    private Scanner scanner = new Scanner(System.in);

    // Display the main menu
    public void displayMenu() {

        System.out.println("\n==================================");
        System.out.println("   SMART CAMPUS PARKING SYSTEM");
        System.out.println("==================================");

        System.out.println("1. Register / Login");
        System.out.println("2. Register Vehicle");
        System.out.println("3. View Available Parking Slots");
        System.out.println("4. Allocate Parking Slot");
        System.out.println("5. Find My Parked Vehicle");
        System.out.println("6. Exit Parking");
        System.out.println("7. View Parking Report");
        System.out.println("8. Exit Application");
        System.out.println("9. View My Parking History");

        System.out.println("----------------------------------");
        System.out.print("Enter your choice: ");
    }

    // Get menu choice
    public int getChoice() {

        String input = scanner.nextLine();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Get user input
    public String getInput(String message) {

        System.out.print(message);
        return scanner.nextLine();
    }

    // Display a message
    public void showMessage(String message) {
        System.out.println(message);
    }

    // Close scanner
    public void closeScanner() {
        scanner.close();
    }
}
