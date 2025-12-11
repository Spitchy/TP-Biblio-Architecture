package com.bibliotheque.archiservice.core.data;

/**
 * Entité représentant un emprunt. Utilisée uniquement en interne.
 */
public class Loan {
    private final long id;
    private final Book book;
    private final String userName;
    private boolean isReturned;

    public Loan(long id, Book book, String userName) {
        this.id = id;
        this.book = book;
        this.userName = userName;
        this.isReturned = false;
    }

    // Getters et Setters...
    public long getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public String getUserName() {
        return userName;
    }

    public boolean isReturned() {
        return isReturned;
    }

    public void setReturned(boolean returned) {
        isReturned = returned;
    }
}