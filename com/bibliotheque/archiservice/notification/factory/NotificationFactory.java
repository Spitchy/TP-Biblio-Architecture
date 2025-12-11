package com.bibliotheque.archiservice.notification.factory;

import com.bibliotheque.archiservice.notification.observer.LoanPublisher;
import com.bibliotheque.archiservice.notification.strategy.ConsoleNotificationStrategy;
import com.bibliotheque.archiservice.notification.strategy.EmailNotificationStrategy;
import com.bibliotheque.archiservice.notification.strategy.NotificationStrategy;

/**
 * Pattern : Factory Method - Fournit une méthode pour créer des objets de
 * notification.
 * Ici, elle est utilisée pour masquer la complexité de l'initialisation de
 * l'Observer.
 * - voir https://refactoring.guru/design-patterns/factory-method
 */
public class NotificationFactory {

    private final LoanPublisher publisher;

    public NotificationFactory(LoanPublisher publisher) {
        this.publisher = publisher;
    }

    // Factory pour créer les stratégies (peut être étendu pour d'autres types)
    public NotificationStrategy create(String type) {
        switch (type.toLowerCase()) {
            case "email":
                return new EmailNotificationStrategy();
            case "console":
                return new ConsoleNotificationStrategy();
            default:
                throw new IllegalArgumentException("Type de notification inconnu : " + type);
        }
    }

    // Utilisée par le Service Layer pour déclencher l'événement
    public void createAndNotifyLoan(long loanId, String userName, String bookTitle) {
        String message = "Un nouvel emprunt a été créé (ID=" + loanId + ") par " + userName + " pour le livre '"
                + bookTitle + "'.";

        // Pattern : Observer - Déclenche la notification pour tous les abonnés
        publisher.notifySubscribers(message);
    }
}