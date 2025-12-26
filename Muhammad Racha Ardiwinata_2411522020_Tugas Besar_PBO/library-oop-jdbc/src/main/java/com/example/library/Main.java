package com.example.library;

import com.example.library.model.Book;
import com.example.library.model.Loan;
import com.example.library.model.Member;
import com.example.library.repo.BookRepository;
import com.example.library.repo.LoanRepository;
import com.example.library.repo.MemberRepository;
import com.example.library.service.LoanService;
import com.example.library.util.DbInit;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Inisialisasi database
        DbInit.init();

        // Repository (objek)
        BookRepository bookRepo = new BookRepository();
        MemberRepository memberRepo = new MemberRepository();
        LoanRepository loanRepo = new LoanRepository();

        // Service (objek)
        LoanService loanService = new LoanService(bookRepo, memberRepo, loanRepo);

        // Scanner input
        Scanner sc = new Scanner(System.in);

        // Loop menu (perulangan)
        while (true) {
            System.out.println("\n=== SISTEM PERPUSTAKAAN (OOP + JDBC) ===");
            System.out.println("1. CRUD Buku");
            System.out.println("2. CRUD Member");
            System.out.println("3. Pinjam Buku");
            System.out.println("4. Kembalikan Buku");
            System.out.println("5. Lihat Semua Loan");
            System.out.println("6. Cari Buku (String)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            String choice = sc.nextLine();

            // Exception handling agar aplikasi tidak langsung berhenti
            try {
                switch (choice) { // percabangan
                    case "1" -> menuCrudBook(sc, bookRepo);
                    case "2" -> menuCrudMember(sc, memberRepo);
                    case "3" -> menuBorrow(sc, loanService);
                    case "4" -> menuReturn(sc, loanService);
                    case "5" -> showLoans(loanRepo);
                    case "6" -> searchBooks(sc, bookRepo);
                    case "0" -> {
                        System.out.println("Selesai.");
                        return;
                    }
                    default -> System.out.println("Pilihan tidak valid.");
                }
            } catch (Exception e) {
                System.out.println("Terjadi error: " + e.getMessage());
            }
        }
    }

    // CRUD Buku
    private static void menuCrudBook(Scanner sc, BookRepository repo) throws Exception {
        System.out.println("\n--- CRUD Buku ---");
        System.out.println("1. Tambah");
        System.out.println("2. Lihat Semua");
        System.out.println("3. Update");
        System.out.println("4. Delete");
        System.out.print("Pilih: ");

        String c = sc.nextLine();

        if ("1".equals(c)) { // percabangan
            System.out.print("ISBN: ");
            String isbn = sc.nextLine().trim();

            System.out.print("Judul: ");
            String title = sc.nextLine().trim();

            System.out.print("Penulis: ");
            String author = sc.nextLine().trim();

            System.out.print("Stok: ");
            int stock = Integer.parseInt(sc.nextLine()); // bisa memicu exception

            Book created = repo.create(new Book(0, isbn, title, author, stock));
            System.out.println("Berhasil tambah: " + created);

        } else if ("2".equals(c)) {
            List<Book> books = repo.findAll(); // Collection: List
            books.forEach(System.out::println);

        } else if ("3".equals(c)) {
            System.out.print("ID Buku: ");
            int id = Integer.parseInt(sc.nextLine());

            Book b = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Buku tidak ditemukan."));

            System.out.print("Judul baru: ");
            b.setTitle(sc.nextLine().trim());

            System.out.print("Penulis baru: ");
            b.setAuthor(sc.nextLine().trim());

            System.out.print("Stok baru: ");
            b.setStock(Integer.parseInt(sc.nextLine()));

            boolean ok = repo.update(b);
            System.out.println(ok ? "Update berhasil." : "Update gagal.");

        } else if ("4".equals(c)) {
            System.out.print("ID Buku: ");
            int id = Integer.parseInt(sc.nextLine());

            boolean ok = repo.delete(id);
            System.out.println(ok ? "Delete berhasil." : "Delete gagal.");

        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    // CRUD Member
    private static void menuCrudMember(Scanner sc, MemberRepository repo) throws Exception {
        System.out.println("\n--- CRUD Member ---");
        System.out.println("1. Tambah");
        System.out.println("2. Lihat Semua");
        System.out.println("3. Update");
        System.out.println("4. Delete");
        System.out.print("Pilih: ");

        String c = sc.nextLine();

        if ("1".equals(c)) {
            System.out.print("Nama: ");
            String name = sc.nextLine().trim();

            System.out.print("No HP: ");
            String phone = sc.nextLine().trim();

            // Date manipulation: join date hari ini
            Member created = repo.create(new Member(0, name, phone, LocalDate.now()));
            System.out.println("Berhasil tambah: " + created);

        } else if ("2".equals(c)) {
            List<Member> members = repo.findAll();
            members.forEach(System.out::println);

        } else if ("3".equals(c)) {
            System.out.print("ID Member: ");
            int id = Integer.parseInt(sc.nextLine());

            Member m = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Member tidak ditemukan."));

            System.out.print("Nama baru: ");
            m.setName(sc.nextLine().trim());

            System.out.print("No HP baru: ");
            m.setPhone(sc.nextLine().trim());

            boolean ok = repo.update(m);
            System.out.println(ok ? "Update berhasil." : "Update gagal.");

        } else if ("4".equals(c)) {
            System.out.print("ID Member: ");
            int id = Integer.parseInt(sc.nextLine());

            boolean ok = repo.delete(id);
            System.out.println(ok ? "Delete berhasil." : "Delete gagal.");

        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    // Pinjam buku
    private static void menuBorrow(Scanner sc, LoanService service) throws Exception {
        System.out.println("\n--- Pinjam Buku ---");
        System.out.print("ID Member: ");
        int memberId = Integer.parseInt(sc.nextLine());

        System.out.print("ID Buku: ");
        int bookId = Integer.parseInt(sc.nextLine());

        System.out.print("Durasi (hari): ");
        int days = Integer.parseInt(sc.nextLine());

        Loan loan = service.borrowBook(memberId, bookId, days);
        System.out.println("Berhasil pinjam: " + loan);
    }

    // Kembalikan buku
    private static void menuReturn(Scanner sc, LoanService service) throws Exception {
        System.out.println("\n--- Kembalikan Buku ---");
        System.out.print("ID Loan: ");
        int loanId = Integer.parseInt(sc.nextLine());

        Loan updated = service.returnBook(loanId);
        System.out.println("Berhasil kembali: " + updated);
        System.out.println("Denda: " + updated.getFine());
    }

    // Lihat semua loan
    private static void showLoans(LoanRepository repo) throws Exception {
        System.out.println("\n--- Semua Loan ---");
        List<Loan> loans = repo.findAll();
        loans.forEach(System.out::println);
    }

    // Cari buku (String manipulation + Collection)
    private static void searchBooks(Scanner sc, BookRepository repo) throws Exception {
        System.out.print("\nKeyword (judul/penulis/isbn): ");
        String keyword = sc.nextLine();

        List<Book> books = repo.searchByKeyword(keyword);

        // Collection framework: Map (contoh penggunaan)
        Map<Integer, Book> map = new HashMap<>();
        for (Book b : books) { // perulangan
            map.put(b.getId(), b);
        }

        System.out.println("Hasil pencarian (" + map.size() + "):");
        for (Book b : map.values()) {
            System.out.println(b);
        }
    }
}
