package com.example.library.repo;

import com.example.library.model.Book;
import com.example.library.util.Db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookRepository implements CrudRepository<Book> {

    @Override
    public Book create(Book b) throws Exception {
        String sql = "INSERT INTO books(isbn, title, author, stock) VALUES(?,?,?,?)";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, b.getIsbn());   // set isbn
            ps.setString(2, b.getTitle());  // set title
            ps.setString(3, b.getAuthor()); // set author
            ps.setInt(4, b.getStock());     // set stock

            ps.executeUpdate(); // eksekusi insert

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1); // ambil id auto increment
                    return new Book(id, b.getIsbn(), b.getTitle(), b.getAuthor(), b.getStock());
                }
            }
        }
        throw new SQLException("Gagal insert buku.");
    }

    @Override
    public List<Book> findAll() throws Exception {
        String sql = "SELECT id, isbn, title, author, stock FROM books ORDER BY id DESC";
        List<Book> list = new ArrayList<>(); // Collection: List

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) { // perulangan
                list.add(new Book(
                        rs.getInt("id"),
                        rs.getString("isbn"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("stock")
                ));
            }
        }
        return list;
    }

    @Override
    public Optional<Book> findById(int id) throws Exception {
        String sql = "SELECT id, isbn, title, author, stock FROM books WHERE id = ?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id); // set parameter id

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Book b = new Book(
                            rs.getInt("id"),
                            rs.getString("isbn"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getInt("stock")
                    );
                    return Optional.of(b);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public boolean update(Book b) throws Exception {
        String sql = "UPDATE books SET isbn=?, title=?, author=?, stock=? WHERE id=?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getIsbn());
            ps.setString(2, b.getTitle());
            ps.setString(3, b.getAuthor());
            ps.setInt(4, b.getStock());
            ps.setInt(5, b.getId());

            return ps.executeUpdate() > 0; // true jika ada baris yang terupdate
        }
    }

    @Override
    public boolean delete(int id) throws Exception {
        String sql = "DELETE FROM books WHERE id=?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // Tambahan: cari buku pakai keyword (String manipulation)
    public List<Book> searchByKeyword(String keyword) throws Exception {
        // Normalisasi keyword: trim, lower, hilangkan spasi ganda
        String cleaned = keyword.trim().toLowerCase().replaceAll("\\s+", " ");

        String sql = """
            SELECT id, isbn, title, author, stock
            FROM books
            WHERE lower(title) LIKE ? OR lower(author) LIKE ? OR lower(isbn) LIKE ?
            ORDER BY id DESC
        """;

        List<Book> list = new ArrayList<>();

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String like = "%" + cleaned + "%"; // String concat
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setString(3, like);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Book(
                            rs.getInt("id"),
                            rs.getString("isbn"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getInt("stock")
                    ));
                }
            }
        }
        return list;
    }
}
