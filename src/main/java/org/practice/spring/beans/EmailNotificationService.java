package org.practice.spring.beans;

public class EmailNotificationService implements NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("Sending the message: '" + message + "'...");
    }
}
