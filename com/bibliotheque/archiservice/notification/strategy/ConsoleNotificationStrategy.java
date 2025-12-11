package com.bibliotheque.archiservice.notification.strategy;

// Pattern : Strategy - Implémentation concrète : envoi sur la console
public class ConsoleNotificationStrategy implements NotificationStrategy {
    @Override
    public void send(String message) {
        System.out.println(">> [CONSOLE NOTIF] Notification envoyée : " + message);
    }
}