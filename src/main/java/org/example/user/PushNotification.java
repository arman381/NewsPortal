package org.example.user;

public class PushNotification implements NotificationStrategy {
    public void notifyUser(String username, String message) {
        System.out.println("[Push] " + username + ": " + message);
    }
}
