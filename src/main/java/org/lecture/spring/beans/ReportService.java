package org.lecture.spring.beans;

public class ReportService {
    private NotificationService notificationService; // opcional
    private String reportTitle;
    private int maxRows;

    // Constructor vacío obligatorio para inyección por Setter
    public ReportService() {}

    // Setters que Spring usará
    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void setReportTitle(String reportTitle) {
        this.reportTitle = reportTitle;
    }

    public void setMaxRows(int maxRows) {
        this.maxRows = maxRows;
    }

    public void generateReport() {
        System.out.println("Generating report: " + reportTitle + " (max " + maxRows + " rows)");
        if (notificationService != null) {
            notificationService.sendNotification("Report '" + reportTitle + "' generated");
        }
    }
}