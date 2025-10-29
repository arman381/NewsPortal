package org.example.user;

public class EmailNotification implements NotificationStrategy {
    public void notifyUser(String username, String message) {
        System.out.println("[Email] " + username + ": " + message);
    }
}
