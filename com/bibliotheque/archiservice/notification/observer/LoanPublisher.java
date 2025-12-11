package com.bibliotheque.archiservice.notification.observer;

import com.bibliotheque.archiservice.notification.strategy.NotificationStrategy;
import java.util.ArrayList;
import java.util.List;

/**
 * Pattern : Observer - Gère la liste des abonnés (Subscribers)
 * et les notifie lorsqu'un événement important (un prêt) se produit.
 * * Les NotificationStrategy implémentent LoanSubscriber et sont utilisées ici
 * comme Abonnés.
 * - voir https://refactoring.guru/design-patterns/observer
 */
public class LoanPublisher {

    // La liste des abonnés (observateurs)
    private final List<NotificationStrategy> subscribers = new ArrayList<>();

    // Abonnement d'un nouvel observateur
    public void subscribe(NotificationStrategy subscriber) {
        subscribers.add(subscriber);
        System.out.println("LOGIC: Nouveau notificateur abonné : " + subscriber.getClass().getSimpleName());
    }

    // Désabonnement d'un observateur (non utilisé ici mais bonne pratique)
    public void unsubscribe(NotificationStrategy subscriber) {
        subscribers.remove(subscriber);
    }

    // Méthode de notification (appelée lors d'un nouvel emprunt)
    public void notifySubscribers(String message) {
        System.out.println("LOGIC: Déclenchement de l'événement de notification...");
        for (NotificationStrategy subscriber : subscribers) {
            // Chaque stratégie concrète (Console, Email, etc.) gère sa propre notification
            subscriber.send(message);
        }
    }
}