package com.example.forum.dao;

import com.example.forum.config.DBConfig;
import com.example.forum.model.User;
import com.example.forum.model.UserRole;
import com.example.forum.util.DateTimeUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UserDAO {
    private static final Logger LOG = Logger.getLogger(UserDAO.class.getName());

    public User findById(int id) {
        String sql = "SELECT id, username, email, password_hash, role, is_active, avatar_url, bio, created_at FROM users WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? mapRow(rs) : null;
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "findById failed", e);
            return null;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public User findByEmail(String email) {
        if (email == null) return null;
        String sql = "SELECT id, username, email, password_hash, role, is_active, avatar_url, bio, created_at FROM users WHERE email = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, email.trim());
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? mapRow(rs) : null;
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "findByEmail failed", e);
            return null;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public User findByUsername(String username) {
        if (username == null) return null;
        String sql = "SELECT id, username, email, password_hash, role, is_active, avatar_url, bio, created_at FROM users WHERE username = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, username.trim());
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? mapRow(rs) : null;
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "findByUsername failed", e);
            return null;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public int create(User user) {
        String sql = "INSERT INTO users (username, email, password_hash, role, is_active, avatar_url, bio) VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, user.getUsername());
                ps.setString(2, user.getEmail());
                ps.setString(3, user.getPasswordHash());
                ps.setString(4, user.getRole().name());
                ps.setInt(5, user.isActive() ? 1 : 0);
                ps.setString(6, user.getAvatarUrl());
                ps.setString(7, user.getBio());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "create failed", e);
            throw new RuntimeException(e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
        return -1;
    }

    public boolean update(User user) {
        String sql = "UPDATE users SET username = ?, email = ?, role = ?, is_active = ?, avatar_url = ?, bio = ? WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, user.getUsername());
                ps.setString(2, user.getEmail());
                ps.setString(3, user.getRole().name());
                ps.setInt(4, user.isActive() ? 1 : 0);
                ps.setString(5, user.getAvatarUrl());
                ps.setString(6, user.getBio());
                ps.setInt(7, user.getId());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "update failed", e);
            return false;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM users WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "delete failed", e);
            return false;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public List<User> findAll(int page, int size) {
        List<User> list = new ArrayList<>();
        String sql = "SELECT id, username, email, password_hash, role, is_active, avatar_url, bio, created_at FROM users ORDER BY created_at DESC LIMIT ? OFFSET ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, size);
                ps.setInt(2, (page - 1) * size);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "findAll failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
        return list;
    }

    public int countAll() {
        String sql = "SELECT COUNT(*) FROM users";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "countAll failed", e);
            return 0;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public List<User> searchByUsername(String q) {
        List<User> list = new ArrayList<>();
        if (q == null || q.trim().isEmpty()) return list;
        String sql = "SELECT id, username, email, password_hash, role, is_active, avatar_url, bio, created_at FROM users WHERE username LIKE ? ORDER BY username LIMIT 50";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, "%" + q.trim() + "%");
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "searchByUsername failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
        return list;
    }

    public boolean updatePassword(int id, String newHash) {
        String sql = "UPDATE users SET password_hash = ? WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, newHash);
                ps.setInt(2, id);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "updatePassword failed", e);
            return false;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public boolean toggleActive(int id) {
        String sql = "UPDATE users SET is_active = CASE WHEN is_active = 1 THEN 0 ELSE 1 END WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "toggleActive failed", e);
            return false;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    private static User mapRow(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email"));
        u.setPasswordHash(rs.getString("password_hash"));
        String r = rs.getString("role");
        u.setRole(r != null ? UserRole.valueOf(r) : UserRole.STUDENT);
        u.setActive(rs.getInt("is_active") == 1);
        u.setAvatarUrl(rs.getString("avatar_url"));
        u.setBio(rs.getString("bio"));
        u.setCreatedAt(DateTimeUtil.parse(rs.getString("created_at")));
        return u;
    }
}
