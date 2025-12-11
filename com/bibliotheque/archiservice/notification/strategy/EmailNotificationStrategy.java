package com.bibliotheque.archiservice.notification.strategy;

// Pattern : Strategy - Implémentation concrète : simulation d'envoi par email
public class EmailNotificationStrategy implements NotificationStrategy {
    @Override
    public void send(String message) {
        System.out.println(">> [EMAIL NOTIF] Simulation d'envoi d'email à l'admin : " + message);
    }
}