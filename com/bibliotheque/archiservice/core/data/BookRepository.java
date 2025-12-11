package com.bibliotheque.archiservice.core.data;

import java.util.List;
import java.util.Optional;

// Pattern : Repository - Définit le contrat d'accès aux données pour l'entité Book
// - voir https://martinfowler.com/eaaCatalog/repository.html
public interface BookRepository {
    Book save(Book book);

    Optional<Book> findById(long id);

    List<Book> findAll();
}