package com.example.library.repo;

import com.example.library.model.Loan;
import com.example.library.util.Db;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LoanRepository implements CrudRepository<Loan> {

    @Override
    public Loan create(Loan l) throws Exception {
        String sql = """
            INSERT INTO loans(member_id, book_id, loan_date, due_date, return_date, fine, status)
            VALUES(?,?,?,?,?,?,?)
        """;

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, l.getMemberId());
            ps.setInt(2, l.getBookId());
            ps.setString(3, l.getLoanDate().toString());
            ps.setString(4, l.getDueDate().toString());
            ps.setString(5, l.getReturnDate() == null ? null : l.getReturnDate().toString());
            ps.setDouble(6, l.getFine());
            ps.setString(7, l.getStatus());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    return new Loan(id, l.getMemberId(), l.getBookId(),
                            l.getLoanDate(), l.getDueDate(), l.getReturnDate(), l.getFine(), l.getStatus());
                }
            }
        }
        throw new SQLException("Gagal insert loan.");
    }

    @Override
    public List<Loan> findAll() throws Exception {
        String sql = "SELECT * FROM loans ORDER BY id DESC";
        List<Loan> list = new ArrayList<>();

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public Optional<Loan> findById(int id) throws Exception {
        String sql = "SELECT * FROM loans WHERE id=?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public boolean update(Loan l) throws Exception {
        String sql = """
            UPDATE loans
            SET member_id=?, book_id=?, loan_date=?, due_date=?, return_date=?, fine=?, status=?
            WHERE id=?
        """;

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, l.getMemberId());
            ps.setInt(2, l.getBookId());
            ps.setString(3, l.getLoanDate().toString());
            ps.setString(4, l.getDueDate().toString());
            ps.setString(5, l.getReturnDate() == null ? null : l.getReturnDate().toString());
            ps.setDouble(6, l.getFine());
            ps.setString(7, l.getStatus());
            ps.setInt(8, l.getId());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(int id) throws Exception {
        String sql = "DELETE FROM loans WHERE id=?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // Helper: mapping ResultSet ke object Loan
    private Loan mapRow(ResultSet rs) throws SQLException {
        LocalDate returnDate = null; // default null

        String ret = rs.getString("return_date");
        if (ret != null) { // percabangan
            returnDate = LocalDate.parse(ret);
        }

        return new Loan(
                rs.getInt("id"),
                rs.getInt("member_id"),
                rs.getInt("book_id"),
                LocalDate.parse(rs.getString("loan_date")),
                LocalDate.parse(rs.getString("due_date")),
                returnDate,
                rs.getDouble("fine"),
                rs.getString("status")
        );
    }
}
