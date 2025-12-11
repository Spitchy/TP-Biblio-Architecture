package com.bibliotheque.archiservice.app;

import java.util.Scanner;
import com.bibliotheque.archiservice.core.data.LibraryMemory;
import com.bibliotheque.archiservice.core.data.BookRepositoryImpl;
import com.bibliotheque.archiservice.core.service.BookService;
import com.bibliotheque.archiservice.core.service.LoanService;
import com.bibliotheque.archiservice.dto.BookDTO;
import com.bibliotheque.archiservice.dto.LoanDTO;
import com.bibliotheque.archiservice.notification.observer.LoanPublisher;
import com.bibliotheque.archiservice.notification.strategy.ConsoleNotificationStrategy;
import com.bibliotheque.archiservice.notification.strategy.EmailNotificationStrategy;
import com.bibliotheque.archiservice.notification.factory.NotificationFactory;

/**
 * Classe principale de l'application.
 * Gère l'affichage du menu et les interactions utilisateur.
 * * Simule une architecture SOA par la séparation des packages/concerns :
 * - app : Couche de Présentation/Contrôleur (UI Console ici)
 * - core.service : Couche Service (Logique Métier - Service Layer)
 * - core.data : Couche Données (Repository, Dépôt en mémoire - Repository
 * Pattern)
 * - dto : Objets de Transfert de Données (DTO Pattern)
 * - notification.* : Modules de Services Externes (SOA Simulation)
 */
public class App {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final BookService BOOK_SERVICE;
    private static final LoanService LOAN_SERVICE;

    static {
        // Pattern : Singleton - LibraryMemory garantit une seule instance pour les
        // données - voir https://refactoring.guru/design-patterns/singleton
        LibraryMemory libraryMemory = LibraryMemory.getInstance();

        // Initialisation des dépendances
        BookRepositoryImpl bookRepository = new BookRepositoryImpl(libraryMemory);

        // Pattern : Observer (Sujet/Publisher) - L'objet qui notifie les abonnés lors
        // d'un prêt - voir https://refactoring.guru/design-patterns/observer
        LoanPublisher loanPublisher = new LoanPublisher();

        // Pattern : Factory Method - Utilisé par les services pour créer des
        // notifications - voir https://refactoring.guru/design-patterns/factory-method
        NotificationFactory notificationFactory = new NotificationFactory(loanPublisher);

        BOOK_SERVICE = new BookService(bookRepository);
        // Pattern : Service Layer - LoanService contient la logique métier de prêt
        // - voir https://martinfowler.com/eaaCatalog/serviceLayer.html
        LOAN_SERVICE = new LoanService(bookRepository, libraryMemory, notificationFactory);

        // Configuration initiale des stratégies de notification (pour l'exemple)
        loanPublisher.subscribe(new ConsoleNotificationStrategy()); // Notification par défaut
        loanPublisher.subscribe(new EmailNotificationStrategy()); // Seconde notification

        // Chargement de quelques données initiales
        loadInitialData();
    }

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            displayMenu();
            String choice = SCANNER.nextLine();

            try {
                switch (choice) {
                    case "1":
                        listAllBooks();
                        break;
                    case "2":
                        borrowBook();
                        break;
                    case "3":
                        returnBook();
                        break;
                    case "4":
                        listAllLoans();
                        break;
                    case "5":
                        running = false;
                        System.out.println("Fermeture de l'application. Au revoir !");
                        break;
                    default:
                        System.out.println("Choix invalide. Veuillez réessayer.");
                }
            } catch (Exception e) {
                System.err.println("Une erreur s'est produite : " + e.getMessage());
            }
            System.out.println("----------------------------------------");
        }
        SCANNER.close();
    }

    // --- Méthodes d'Interaction (Couche de Présentation) ---

    private static void displayMenu() {
        System.out.println("\n*** Ma Petite Bibliothèque (SOA Simulation) ***");
        System.out.println("1. Afficher tous les livres disponibles (DTO)");
        System.out.println("2. Emprunter un livre (Observer + Strategy)");
        System.out.println("3. Rendre un livre");
        System.out.println("4. Afficher tous les emprunts");
        System.out.println("5. Quitter");
        System.out.print("Entrez votre choix : ");
    }

    private static void listAllBooks() {
        System.out.println("\nListe des livres disponibles :");
        for (BookDTO bookDTO : BOOK_SERVICE.getAllBooks()) {
            // Pattern : DTO (Data Transfer Object) - on n'expose pas l'objet interne Book
            // - voir https://martinfowler.com/eaaCatalog/dataTransferObject.html
            System.out.println("ID: " + bookDTO.getId() +
                    ", Titre: " + bookDTO.getTitle() +
                    ", Auteur: " + bookDTO.getAuthor() +
                    ", Disponible: " + (bookDTO.isAvailable() ? "Oui" : "Non"));
        }
    }

    private static void borrowBook() {
        System.out.print("Entrez l'ID du livre à emprunter : ");
        long bookId = Long.parseLong(SCANNER.nextLine());
        System.out.print("Entrez le nom de l'utilisateur : ");
        String userName = SCANNER.nextLine();

        try {
            LoanDTO loan = LOAN_SERVICE.borrowBook(bookId, userName);
            System.out.println("Livre emprunté avec succès ! Détails : ID Prêt=" + loan.getId() + ", Livre="
                    + loan.getBookTitle());
        } catch (Exception e) {
            System.out.println("Échec de l'emprunt : " + e.getMessage());
        }
    }

    private static void returnBook() {
        System.out.print("Entrez l'ID du prêt à retourner : ");
        long loanId = Long.parseLong(SCANNER.nextLine());

        try {
            LOAN_SERVICE.returnBook(loanId);
            System.out.println("Livre retourné avec succès !");
        } catch (Exception e) {
            System.out.println("Échec du retour : " + e.getMessage());
        }
    }

    private static void listAllLoans() {
        System.out.println("\nListe des emprunts en cours :");
        for (LoanDTO loanDTO : LOAN_SERVICE.getAllLoans()) {
            // Pattern : DTO (Data Transfer Object)
            // - voir https://martinfowler.com/eaaCatalog/dataTransferObject.html
            System.out.println("ID Prêt: " + loanDTO.getId() +
                    ", Livre: " + loanDTO.getBookTitle() +
                    ", Utilisateur: " + loanDTO.getUserName() +
                    ", Statut: " + (loanDTO.isReturned() ? "Retourné" : "En cours"));
        }
    }

    // Création de quelques données pour la démo
    private static void loadInitialData() {
        BOOK_SERVICE.createBook("Le Seigneur des Anneaux", "J.R.R. Tolkien");
        BOOK_SERVICE.createBook("1984", "George Orwell");
        BOOK_SERVICE.createBook("Fondation", "Isaac Asimov");
    }
}