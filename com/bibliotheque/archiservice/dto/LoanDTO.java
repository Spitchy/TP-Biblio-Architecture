package com.bibliotheque.archiservice.dto;

import com.bibliotheque.archiservice.core.data.Loan;

// Pattern : DTO (Data Transfer Object) - voir https://martinfowler.com/eaaCatalog/dataTransferObject.html
public class LoanDTO {
    private final long id;
    private final String bookTitle;
    private final String userName;
    private final boolean isReturned;

    public LoanDTO(long id, String bookTitle, String userName, boolean isReturned) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.userName = userName;
        this.isReturned = isReturned;
    }

    // Méthode utilitaire pour convertir l'entité interne en DTO
    public static LoanDTO fromEntity(Loan loan) {
        return new LoanDTO(loan.getId(), loan.getBook().getTitle(), loan.getUserName(), loan.isReturned());
    }

    // Getters...
    public long getId() {
        return id;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getUserName() {
        return userName;
    }

    public boolean isReturned() {
        return isReturned;
    }
}