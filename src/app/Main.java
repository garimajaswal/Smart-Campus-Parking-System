
package app;
import model.ParkingTicket;
import java.util.List;

import model.User;
import model.Vehicle;
import model.ParkingSlot;

import java.time.LocalDateTime;
import java.sql.Connection;

import dao.UserDAO;
import dao.VehicleDAO;
import dao.ParkingSlotDAO;
import dao.ParkingTicketDAO;
import dao.ReportDAO;

import service.AuthService;
import service.VehicleService;
import service.ParkingService;
import service.AllocationService;
import service.VehicleFinderService;
import service.DurationService;
import service.ReportService;

import util.DBConnection;
import monitor.ParkingMonitor;
import ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {

        // Step 1: Connect to database
        Connection connection = DBConnection.getConnection();

        if (connection == null) {
            System.out.println("Please check your database setup.");
            return;
        }

        // Step 2: Create DAO objects
        UserDAO userDAO = new UserDAO(connection);
        VehicleDAO vehicleDAO = new VehicleDAO(connection);
        ParkingSlotDAO slotDAO = new ParkingSlotDAO(connection);
        ParkingTicketDAO ticketDAO = new ParkingTicketDAO(connection);
        ReportDAO reportDAO = new ReportDAO(connection);

        // Step 3: Create service objects
        AuthService authService = new AuthService(userDAO);
        VehicleService vehicleService = new VehicleService(vehicleDAO);
        ParkingService parkingService = new ParkingService(slotDAO);

        AllocationService allocationService =
                new AllocationService(slotDAO, ticketDAO);

        VehicleFinderService finderService =
                new VehicleFinderService(vehicleDAO, ticketDAO, slotDAO);

        DurationService durationService = new DurationService();
        ReportService reportService = new ReportService(reportDAO);

        // Step 4: Create console interface
        ConsoleUI ui = new ConsoleUI();

        // Step 5: Start background parking monitor
        ParkingMonitor monitor = new ParkingMonitor(reportDAO);
        monitor.start();

        // Step 6: Display application menu
        boolean running = true;
        User loggedInUser = null;

        while (running) {

            ui.displayMenu();

            int choice = ui.getChoice();

            switch (choice) {

                // Register or Login
                case 1: {

                    System.out.println("\n1. Register");
                    System.out.println("2. Login");

                    System.out.print("Enter your choice: ");
                    int authChoice = ui.getChoice();

                    if (authChoice == 1) {

                        String name = ui.getInput("Enter your name: ");
                        String email = ui.getInput("Enter your email: ");
                        String password = ui.getInput("Enter password: ");

                        User newUser = new User(
                                0, name, email, password
                        );

                        authService.register(newUser, "STUDENT");

                    } else if (authChoice == 2) {

                        String email = ui.getInput("Enter your email: ");
                        String password = ui.getInput("Enter password: ");

                        loggedInUser = authService.login(email, password);

                    } else {
                        ui.showMessage("Invalid choice!");
                    }

                    break;
                }

                // Register Vehicle
                case 2: {

                    int userId;

                    try {
                        userId = Integer.parseInt(
                                ui.getInput("Enter your User ID: ")
                        );
                    } catch (NumberFormatException e) {
                        ui.showMessage("Invalid User ID!");
                        break;
                    }

                    String registrationNumber =
                            ui.getInput("Enter vehicle registration number: ");

                    String vehicleModel =
                            ui.getInput("Enter vehicle model: ");

                    String vehicleType =
                            ui.getInput("Enter vehicle type (CAR/BIKE/TRUCK): ");

                    boolean registered = vehicleService.registerVehicle(
                            0,
                            userId,
                            registrationNumber,
                            vehicleModel,
                            vehicleType
                    );

                    if (registered) {
                        ui.showMessage("Vehicle registered successfully!");
                    } else {
                        ui.showMessage("Vehicle registration failed!");
                    }

                    break;
                }

                // View Available Parking Slots
                case 3: {

                    parkingService.showAvailableSlots();

                    break;
                }

                // Allocate Parking Slot
                case 4: {

                    String vehicleNumber =
                            ui.getInput("Enter vehicle registration number: ");

                    Vehicle vehicle =
                            vehicleService.searchVehicle(vehicleNumber);

                    if (vehicle == null) {
                        ui.showMessage("Vehicle not found!");
                        break;
                    }

                    ParkingSlot slot = parkingService.checkAvailability(
                            vehicle.getVehicleType()
                    );

                    if (slot == null) {
                        ui.showMessage("No suitable parking slot available!");
                        break;
                    }

                    allocationService.allocateParking(vehicle, slot);

                    break;
                }

                // Find Parked Vehicle
                case 5: {

                    String searchNumber =
                            ui.getInput("Enter vehicle registration number: ");

                    finderService.findVehicleLocation(searchNumber);

                    break;
                }

                // Exit Parking
                case 6: {

                    String exitNumber =
                            ui.getInput("Enter vehicle registration number: ");

                    Vehicle exitVehicle =
                            vehicleService.searchVehicle(exitNumber);

                    if (exitVehicle == null) {
                        ui.showMessage("Vehicle not found!");
                        break;
                    }

                    int ticketId = ticketDAO.findActiveTicket(
                            exitVehicle.getVehicleId()
                    );

                    if (ticketId == -1) {
                        ui.showMessage("No active parking ticket found!");
                        break;
                    }

                    // Find slot before closing ticket
                    ParkingSlot parkedSlot =
                            slotDAO.findSlotByActiveTicket(ticketId);

                    LocalDateTime entryTime =
                            ticketDAO.getEntryTime(ticketId);

                    LocalDateTime exitTime = LocalDateTime.now();

                    if (entryTime == null || parkedSlot == null) {
                        ui.showMessage("Could not retrieve parking details!");
                        break;
                    }

                    // Calculate parking duration
                    long duration = durationService.calculateDuration(
                            entryTime, exitTime
                    );

                    if (duration < 0) {
                        ui.showMessage("Invalid parking duration!");
                        break;
                    }

                    // Calculate parking charge
                    double charge =
                            durationService.calculateCharge(duration);

                    // Close parking ticket
                    boolean closed = ticketDAO.closeTicket(
                            ticketId,
                            exitTime,
                            duration,
                            charge
                    );

                    if (closed) {

                        boolean slotUpdated = slotDAO.updateSlotStatus(
                                parkedSlot.getSlotId(), "AVAILABLE"
                        );

                        durationService.displayParkingBill(
                                duration, charge
                        );

                        if (slotUpdated) {
                            ui.showMessage(
                                    "Parking completed successfully!"
                            );
                        } else {
                            ui.showMessage(
                                    "Ticket closed, but slot status update failed!"
                            );
                        }

                    } else {
                        ui.showMessage(
                                "Could not complete parking exit!"
                        );
                    }

                    break;
                }

                // View Parking Report
                case 7: {

                    reportService.generateReport();

                    break;
                }

                // Exit Application
                case 8: {

                    running = false;

                    ui.showMessage(
                            "Thank you for using Smart Campus Parking!"
                    );

                    break;
                }


// View My Parking History
case 9: {

    if (loggedInUser == null) {
        ui.showMessage("Please login first!");
        break;
    }

    List<ParkingTicket> history =
            ticketDAO.getParkingHistory(loggedInUser.getUserId());

    if (history.isEmpty()) {
        ui.showMessage("No parking history found!");
        break;
    }

    System.out.println("\n========== MY PARKING HISTORY ==========");

    double totalCharges = 0;

    for (int i = 0; i < history.size(); i++) {

        System.out.println("\nParking Record " + (i + 1));
        System.out.println("----------------------------------");

        ParkingTicket ticket = history.get(i);

        ticket.displayTicket();

        totalCharges += ticket.getParkingCharge();
    }

    System.out.println("\n========== HISTORY SUMMARY ==========");
    System.out.println("Total Parking Sessions: " + history.size());
    System.out.println("Total Parking Charges: Rs. " + totalCharges);

    break;
}


                default: {

                    ui.showMessage(
                            "Invalid choice. Please try again."
                    );

                    break;
                }
            }
        }

        // Step 7: Stop monitor and close resources
        monitor.stopMonitoring();

        ui.closeScanner();

        try {
            connection.close();
            System.out.println("Database connection closed.");

        } catch (Exception e) {
            System.out.println(
                    "Error closing database connection."
            );
        }
    }
}
