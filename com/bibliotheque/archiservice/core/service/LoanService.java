package com.bibliotheque.archiservice.core.service;

import com.bibliotheque.archiservice.core.data.Book;
import com.bibliotheque.archiservice.core.data.BookRepository;
import com.bibliotheque.archiservice.core.data.LibraryMemory;
import com.bibliotheque.archiservice.core.data.Loan;
import com.bibliotheque.archiservice.dto.LoanDTO;
import com.bibliotheque.archiservice.notification.factory.NotificationFactory;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Pattern : Service Layer - Gère la logique métier des emprunts/retours.
 * Interagit avec les Repositories et les services externes (Notifications).
 * - voir https://martinfowler.com/eaaCatalog/serviceLayer.html
 */
public class LoanService {
    private final BookRepository bookRepository;
    private final LibraryMemory memory;
    private final NotificationFactory notificationFactory;

    public LoanService(BookRepository bookRepository, LibraryMemory memory, NotificationFactory notificationFactory) {
        this.bookRepository = bookRepository;
        this.memory = memory;
        this.notificationFactory = notificationFactory;
    }

    public LoanDTO borrowBook(long bookId, String userName) {
        // 1. Logique métier pour l'emprunt
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Livre non trouvé."));

        if (!book.isAvailable()) {
            throw new IllegalStateException("Ce livre est déjà emprunté.");
        }

        // 2. Mise à jour de l'état
        book.setAvailable(false);
        bookRepository.save(book); // Met à jour l'entité dans la mémoire

        // 3. Création du prêt
        Loan newLoan = new Loan(0, book, userName); // ID 0 indique nouvelle entité
        Loan savedLoan = memory.saveLoan(newLoan);

        // 4. Déclenchement de la notification
        // Pattern : Observer - Le loanPublisher (via NotificationFactory) notifie
        // automatiquement
        // tous les abonnés (Console et Email) de la création du prêt.
        notificationFactory.createAndNotifyLoan(savedLoan.getId(), savedLoan.getUserName(),
                savedLoan.getBook().getTitle());

        return LoanDTO.fromEntity(savedLoan); // Pattern : DTO
    }

    public void returnBook(long loanId) {
        // 1. Récupération du prêt
        Loan loan = memory.findLoanById(loanId);
        if (loan == null) {
            throw new IllegalArgumentException("Prêt non trouvé.");
        }

        if (loan.isReturned()) {
            throw new IllegalStateException("Ce livre a déjà été retourné.");
        }

        // 2. Mise à jour de l'état du prêt et du livre
        loan.setReturned(true);
        loan.getBook().setAvailable(true);

        // Le save de loan et book est implicite car les entités sont gérées par les
        // Maps de LibraryMemory

        System.out.println("LOGIC: Livre '" + loan.getBook().getTitle() + "' rendu.");
    }

    public List<LoanDTO> getAllLoans() {
        return memory.findAllLoans().stream()
                .map(LoanDTO::fromEntity) // Pattern : DTO
                .collect(Collectors.toList());
    }
}