package com.example.library.repo;

import com.example.library.model.Member;
import com.example.library.util.Db;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MemberRepository implements CrudRepository<Member> {

    @Override
    public Member create(Member m) throws Exception {
        String sql = "INSERT INTO members(name, phone, join_date) VALUES(?,?,?)";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, m.getName());
            ps.setString(2, m.getPhone());
            ps.setString(3, m.getJoinDate().toString()); // LocalDate to String

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    return new Member(id, m.getName(), m.getPhone(), m.getJoinDate());
                }
            }
        }
        throw new SQLException("Gagal insert member.");
    }

    @Override
    public List<Member> findAll() throws Exception {
        String sql = "SELECT id, name, phone, join_date FROM members ORDER BY id DESC";
        List<Member> list = new ArrayList<>();

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        LocalDate.parse(rs.getString("join_date")) // String to LocalDate
                ));
            }
        }
        return list;
    }

    @Override
    public Optional<Member> findById(int id) throws Exception {
        String sql = "SELECT id, name, phone, join_date FROM members WHERE id = ?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Member m = new Member(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("phone"),
                            LocalDate.parse(rs.getString("join_date"))
                    );
                    return Optional.of(m);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public boolean update(Member m) throws Exception {
        String sql = "UPDATE members SET name=?, phone=?, join_date=? WHERE id=?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getName());
            ps.setString(2, m.getPhone());
            ps.setString(3, m.getJoinDate().toString());
            ps.setInt(4, m.getId());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(int id) throws Exception {
        String sql = "DELETE FROM members WHERE id=?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
