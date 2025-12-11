package com.bibliotheque.archiservice.core.data;

/**
 * Entité représentant un livre. Utilisée uniquement en interne dans la couche
 * 'core'.
 * N'est pas directement exposée aux couches supérieures.
 */
public class Book {
    private final long id;
    private final String title;
    private final String author;
    private boolean isAvailable;

    // Pattern : Builder - Utilisé pour construire un objet Book de manière lisible
    // - voir https://refactoring.guru/design-patterns/builder
    public static class Builder {
        private final long id;
        private final String title;
        private final String author;
        private boolean isAvailable = true; // Par défaut

        public Builder(long id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
        }

        public Builder withAvailability(boolean isAvailable) {
            this.isAvailable = isAvailable;
            return this;
        }

        public Book build() {
            return new Book(this);
        }
    }

    private Book(Builder builder) {
        this.id = builder.id;
        this.title = builder.title;
        this.author = builder.author;
        this.isAvailable = builder.isAvailable;
    }

    // Getters et Setters...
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

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}