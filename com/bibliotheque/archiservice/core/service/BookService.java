package com.bibliotheque.archiservice.core.service;

import com.bibliotheque.archiservice.core.data.Book;
import com.bibliotheque.archiservice.core.data.BookRepository;
import com.bibliotheque.archiservice.dto.BookDTO;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Pattern : Service Layer - Gère la logique métier relative aux livres.
 * - voir https://martinfowler.com/eaaCatalog/serviceLayer.html
 */
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Création d'un livre en utilisant le Builder
    public BookDTO createBook(String title, String author) {
        // Pattern : Builder - Utilisé pour construire l'entité Book de manière propre
        // - voir https://refactoring.guru/design-patterns/builder
        Book newBook = new Book.Builder(0, title, author) // ID 0 indique une nouvelle entité
                .build();
        Book savedBook = bookRepository.save(newBook);
        return BookDTO.fromEntity(savedBook);
    }

    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(BookDTO::fromEntity) // Convertit chaque Book en BookDTO (DTO Pattern)
                .collect(Collectors.toList());
    }
}