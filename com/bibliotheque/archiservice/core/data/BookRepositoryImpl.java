package com.bibliotheque.archiservice.core.data;

import java.util.List;
import java.util.Optional;

/**
 * Implémentation concrète du Repository pour les livres, utilisant
 * LibraryMemory.
 * Pattern : Repository - voir
 * https://martinfowler.com/eaaCatalog/repository.html
 */
public class BookRepositoryImpl implements BookRepository {

    private final LibraryMemory memory;

    public BookRepositoryImpl(LibraryMemory memory) {
        this.memory = memory;
    }

    @Override
    public Book save(Book book) {
        return memory.saveBook(book);
    }

    @Override
    public Optional<Book> findById(long id) {
        // Retourne un Optional pour gérer proprement les cas où le livre n'existe pas
        return Optional.ofNullable(memory.findBookById(id));
    }

    @Override
    public List<Book> findAll() {
        return memory.findAllBooks();
    }
}