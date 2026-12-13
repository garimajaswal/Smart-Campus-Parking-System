
package service;

import dao.ReportDAO;

public class ReportService {

    private ReportDAO reportDAO;

    public ReportService(ReportDAO reportDAO) {
        this.reportDAO = reportDAO;
    }

    // Generate parking occupancy report
    public void generateReport() {

        int total = reportDAO.getTotalSlots();
        int occupied = reportDAO.getOccupiedSlots();
        int available = reportDAO.getAvailableSlots();
        int completed = reportDAO.getCompletedSessions();

        double occupancyPercentage = 0;

        if (total > 0) {
            occupancyPercentage = (occupied * 100.0) / total;
        }

        System.out.println("\n========== CAMPUS PARKING REPORT ==========");

        System.out.println("Total Parking Slots: " + total);
        System.out.println("Occupied Slots: " + occupied);
        System.out.println("Available Slots: " + available);
        System.out.println("Completed Parking Sessions: " + completed);

        System.out.printf("Occupancy Percentage: %.2f%%\n",
                          occupancyPercentage);

        System.out.println("===========================================");
    }
}
