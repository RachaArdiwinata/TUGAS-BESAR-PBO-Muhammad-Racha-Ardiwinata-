package com.example.library.model;

import java.time.LocalDate;

public class Loan {
    // Atribut loan
    private int id;
    private int memberId;
    private int bookId;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate; // boleh null
    private double fine;
    private String status; // BORROWED / RETURNED

    // Constructor
    public Loan(int id, int memberId, int bookId,
                LocalDate loanDate, LocalDate dueDate,
                LocalDate returnDate, double fine, String status) {
        this.id = id;
        this.memberId = memberId;
        this.bookId = bookId;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.fine = fine;
        this.status = status;
    }

    // Getter
    public int getId() { return id; }
    public int getMemberId() { return memberId; }
    public int getBookId() { return bookId; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public double getFine() { return fine; }
    public String getStatus() { return status; }

    // Setter
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public void setFine(double fine) { this.fine = fine; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Loan{id=" + id +
                ", memberId=" + memberId +
                ", bookId=" + bookId +
                ", loanDate=" + loanDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", fine=" + fine +
                ", status='" + status + "'}";
    }
}
