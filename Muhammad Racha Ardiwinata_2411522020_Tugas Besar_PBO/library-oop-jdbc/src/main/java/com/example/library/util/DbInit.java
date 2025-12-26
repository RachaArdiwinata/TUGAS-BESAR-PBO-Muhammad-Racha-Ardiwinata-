package com.example.library.util;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DbInit {

    // Method untuk membuat tabel jika belum ada
    public static void init() {
        // Try-with-resources agar koneksi tertutup otomatis
        try (Connection conn = Db.getConnection(); Statement st = conn.createStatement()) {

            // Tabel buku
            st.execute("""
                CREATE TABLE IF NOT EXISTS books (
                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                  isbn TEXT NOT NULL UNIQUE,
                  title TEXT NOT NULL,
                  author TEXT NOT NULL,
                  stock INTEGER NOT NULL
                );
            """);

            // Tabel member
            st.execute("""
                CREATE TABLE IF NOT EXISTS members (
                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                  name TEXT NOT NULL,
                  phone TEXT NOT NULL,
                  join_date TEXT NOT NULL
                );
            """);

            // Tabel peminjaman
            st.execute("""
                CREATE TABLE IF NOT EXISTS loans (
                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                  member_id INTEGER NOT NULL,
                  book_id INTEGER NOT NULL,
                  loan_date TEXT NOT NULL,
                  due_date TEXT NOT NULL,
                  return_date TEXT,
                  fine REAL NOT NULL DEFAULT 0,
                  status TEXT NOT NULL,
                  FOREIGN KEY(member_id) REFERENCES members(id),
                  FOREIGN KEY(book_id) REFERENCES books(id)
                );
            """);

        } catch (SQLException e) {
            // Menangkap error SQL dan menampilkan pesan
            System.out.println("Gagal inisialisasi database: " + e.getMessage());
        }
    }
}
