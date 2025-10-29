package org.example.user;

public class SmsNotification implements NotificationStrategy {
    public void notifyUser(String username, String message) {
        System.out.println("[SMS] " + username + ": " + message);
    }
}
