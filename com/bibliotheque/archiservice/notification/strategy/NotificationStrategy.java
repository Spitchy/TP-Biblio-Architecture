package com.bibliotheque.archiservice.notification.strategy;

/**
 * Pattern : Strategy - Définit l'interface commune pour tous les algorithmes de
 * notification.
 * - voir https://refactoring.guru/design-patterns/strategy
 */
public interface NotificationStrategy {
    void send(String message);
}