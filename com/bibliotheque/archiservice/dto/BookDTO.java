package com.bibliotheque.archiservice.dto;

import com.bibliotheque.archiservice.core.data.Book;

// Pattern : DTO (Data Transfer Object) - Utilisé pour l'affichage ou le transfert de données
// - voir https://martinfowler.com/eaaCatalog/dataTransferObject.html
public class BookDTO {
    private final long id;
    private final String title;
    private final String author;
    private final boolean isAvailable;

    public BookDTO(long id, String title, String author, boolean isAvailable) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    // Méthode utilitaire pour convertir l'entité interne en DTO
    public static BookDTO fromEntity(Book book) {
        return new BookDTO(book.getId(), book.getTitle(), book.getAuthor(), book.isAvailable());
    }

    // Getters...
    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }
}