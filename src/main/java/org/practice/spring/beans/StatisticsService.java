package org.practice.spring.beans;

public class StatisticsService {

    public StatisticsService() {}

    NotificationService notificationService;
    String reportName;
    int maxCourses;

    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public void setMaxCourses(int maxCourses) {
        this.maxCourses = maxCourses;
    }

    public void generateReport() {
        System.out.println("Generating report: " + reportName + " (max " + maxCourses + " courses)");
        if (notificationService != null) {
            notificationService.sendNotification("Sending notification test");
        }
    }
}
