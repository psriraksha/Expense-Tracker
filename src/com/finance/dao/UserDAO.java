package com.finance.dao;

import com.finance.model.User;
import com.finance.util.DBUtil;

import java.sql.*;

public class UserDAO {

    public static User findByUsername(String username) throws SQLException {
        String sql = "SELECT id, username, email, password_hash, salt, created_at FROM users WHERE username=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));
                    u.setUsername(rs.getString("username"));
                    u.setEmail(rs.getString("email"));
                    u.setPasswordHash(rs.getBytes("password_hash"));
                    u.setSalt(rs.getBytes("salt"));
                    u.setCreatedAt(rs.getTimestamp("created_at"));
                    return u;
                }
            }
        }
        return null;
    }

    public static boolean createUser(String username, String email, byte[] hash, byte[] salt) throws SQLException {
        String sql = "INSERT INTO users (username,email,password_hash,salt) VALUES (?,?,?,?)";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, email);
            ps.setBytes(3, hash);
            ps.setBytes(4, salt);
            int updated = ps.executeUpdate();
            return updated == 1;
        }
    }
}
