package com.bibliotheque.archiservice.notification.observer;

/**
 * Pattern : Observer - Interface Abonnée (Observer).
 * Elle est implémentée par les stratégies de notification.
 */
public interface LoanSubscriber {
    void update(String message);
}