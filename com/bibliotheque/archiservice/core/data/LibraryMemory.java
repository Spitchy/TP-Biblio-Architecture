package com.bibliotheque.archiservice.core.data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Contient toutes les données de l'application en mémoire (simule une base de
 * données).
 */
public class LibraryMemory {

    // Pattern : Singleton - Garantie une seule instance de la mémoire pour
    // l'application - voir https://refactoring.guru/design-patterns/singleton
    private static LibraryMemory instance = null;

    // Attributs pour stocker les entités
    private final Map<Long, Book> books = new HashMap<>();
    private final Map<Long, Loan> loans = new HashMap<>();
    private long bookIdCounter = 1;
    private long loanIdCounter = 1;

    // Constructeur privé pour empêcher l'instanciation directe
    private LibraryMemory() {
    }

    // Méthode statique pour obtenir l'instance unique
    public static LibraryMemory getInstance() {
        if (instance == null) {
            instance = new LibraryMemory();
        }
        return instance;
    }

    // --- Méthodes de Gestion de Données ---

    public Book saveBook(Book book) {
        if (book.getId() == 0) {
            Book newBook = new Book.Builder(bookIdCounter++, book.getTitle(), book.getAuthor())
                    .withAvailability(book.isAvailable())
                    .build();
            books.put(newBook.getId(), newBook);
            return newBook;
        }
        books.put(book.getId(), book);
        return book;
    }

    public Loan saveLoan(Loan loan) {
        if (loan.getId() == 0) {
            Loan newLoan = new Loan(loanIdCounter++, loan.getBook(), loan.getUserName());
            loans.put(newLoan.getId(), newLoan);
            return newLoan;
        }
        loans.put(loan.getId(), loan);
        return loan;
    }

    public Book findBookById(long id) {
        return books.get(id);
    }

    public List<Book> findAllBooks() {
        return new ArrayList<>(books.values());
    }

    public Loan findLoanById(long id) {
        return loans.get(id);
    }

    public List<Loan> findAllLoans() {
        return new ArrayList<>(loans.values());
    }
}