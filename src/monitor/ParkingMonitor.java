
package monitor;

import dao.ReportDAO;

public class ParkingMonitor extends Thread {

    private ReportDAO reportDAO;
    private volatile boolean running = true;

    public ParkingMonitor(ReportDAO reportDAO) {
        this.reportDAO = reportDAO;
        setDaemon(true);
    }

    @Override
    public void run() {

        while (running) {

            try {
                Thread.sleep(30000);

                if (!running) {
                    break;
                }

                int total = reportDAO.getTotalSlots();
                int occupied = reportDAO.getOccupiedSlots();
                int available = reportDAO.getAvailableSlots();

                // Monitor parking data silently.
                // No console output while the user is typing.

            } catch (InterruptedException e) {
                break;
            }
        }
    }

    public void stopMonitoring() {
        running = false;
        interrupt();
    }
}

