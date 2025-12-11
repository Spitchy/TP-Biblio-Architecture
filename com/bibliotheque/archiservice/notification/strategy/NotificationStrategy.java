package com.bibliotheque.archiservice.notification.strategy;

/**
 * Pattern : Strategy - Définit l'interface commune pour tous les algorithmes de
 * notification.
 */
public interface NotificationStrategy {
    void send(String message);
}