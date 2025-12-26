package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.model.Loan;
import com.example.library.repo.BookRepository;
import com.example.library.repo.LoanRepository;
import com.example.library.repo.MemberRepository;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LoanService {
    private final BookRepository bookRepo;
    private final MemberRepository memberRepo;
    private final LoanRepository loanRepo;

    // Denda per hari (perhitungan matematika)
    private static final double FINE_PER_DAY = 2000.0;

    public LoanService(BookRepository bookRepo, MemberRepository memberRepo, LoanRepository loanRepo) {
        this.bookRepo = bookRepo;
        this.memberRepo = memberRepo;
        this.loanRepo = loanRepo;
    }

    // Proses peminjaman
    public Loan borrowBook(int memberId, int bookId, int days) throws Exception {
        // Validasi member ada
        if (memberRepo.findById(memberId).isEmpty()) {
            throw new IllegalArgumentException("Member tidak ditemukan.");
        }

        // Validasi buku ada
        Book b = bookRepo.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Buku tidak ditemukan."));

        // Percabangan: stok harus tersedia
        if (b.getStock() <= 0) {
            throw new IllegalStateException("Stok buku habis. Tidak bisa dipinjam.");
        }

        // Date manipulation
        LocalDate today = LocalDate.now();
        LocalDate due = today.plusDays(days);

        // Buat loan baru
        Loan loan = new Loan(0, memberId, bookId, today, due, null, 0.0, "BORROWED");
        Loan created = loanRepo.create(loan);

        // Update stok buku (kurang 1)
        b.setStock(b.getStock() - 1);
        bookRepo.update(b);

        return created;
    }

    // Proses pengembalian
    public Loan returnBook(int loanId) throws Exception {
        Loan loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Loan tidak ditemukan."));

        // Percabangan: hanya yang masih dipinjam boleh dikembalikan
        if (!"BORROWED".equalsIgnoreCase(loan.getStatus())) {
            throw new IllegalStateException("Loan sudah dikembalikan sebelumnya.");
        }

        // Date manipulation
        LocalDate returned = LocalDate.now();
        loan.setReturnDate(returned);

        // Hitung keterlambatan (math + date)
        long lateDays = ChronoUnit.DAYS.between(loan.getDueDate(), returned);

        // Percabangan: jika telat, denda = hari telat x tarif
        double fine = 0.0;
        if (lateDays > 0) {
            fine = lateDays * FINE_PER_DAY; // perhitungan matematika
        }

        loan.setFine(fine);
        loan.setStatus("RETURNED");

        // Update loan
        loanRepo.update(loan);

        // Tambah stok buku kembali
        Book b = bookRepo.findById(loan.getBookId())
                .orElseThrow(() -> new IllegalArgumentException("Buku tidak ditemukan."));
        b.setStock(b.getStock() + 1);
        bookRepo.update(b);

        return loan;
    }
}
