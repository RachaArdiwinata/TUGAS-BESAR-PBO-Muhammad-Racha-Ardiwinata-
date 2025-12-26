package com.example.library.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Db {
    // Lokasi file SQLite database (dibuat otomatis jika belum ada)
    private static final String URL = "jdbc:sqlite:library.db";

    // Method untuk membuat koneksi ke database
    public static Connection getConnection() throws SQLException {
        // Membuka koneksi JDBC ke SQLite
        Connection conn = DriverManager.getConnection(URL);

        // Mengaktifkan foreign key di SQLite
        conn.createStatement().execute("PRAGMA foreign_keys = ON;");

        // Mengembalikan koneksi
        return conn;
    }
}
