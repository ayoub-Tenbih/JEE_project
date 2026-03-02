package com.example.forum.dao;

import com.example.forum.config.DBConfig;
import com.example.forum.model.Notification;
import com.example.forum.util.DateTimeUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class NotificationDAO {
    private static final Logger LOG = Logger.getLogger(NotificationDAO.class.getName());

    public List<Notification> findByUser(int userId, boolean unreadOnly) {
        List<Notification> list = new ArrayList<>();
        String sql = unreadOnly
                ? "SELECT id, user_id, message, link, is_read, created_at FROM notifications WHERE user_id = ? AND is_read = 0 ORDER BY created_at DESC"
                : "SELECT id, user_id, message, link, is_read, created_at FROM notifications WHERE user_id = ? ORDER BY created_at DESC LIMIT 50";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "findByUser failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
        return list;
    }

    public int create(Notification n) {
        String sql = "INSERT INTO notifications (user_id, message, link) VALUES (?, ?, ?)";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, n.getUserId());
                ps.setString(2, n.getMessage());
                ps.setString(3, n.getLink());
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

    public boolean markRead(int id) {
        String sql = "UPDATE notifications SET is_read = 1 WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "markRead failed", e);
            return false;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public void markAllRead(int userId) {
        String sql = "UPDATE notifications SET is_read = 1 WHERE user_id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, userId);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "markAllRead failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public int countUnread(int userId) {
        String sql = "SELECT COUNT(*) FROM notifications WHERE user_id = ? AND is_read = 0";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getInt(1) : 0;
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "countUnread failed", e);
            return 0;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    private static Notification mapRow(ResultSet rs) throws SQLException {
        Notification n = new Notification();
        n.setId(rs.getInt("id"));
        n.setUserId(rs.getInt("user_id"));
        n.setMessage(rs.getString("message"));
        n.setLink(rs.getString("link"));
        n.setRead(rs.getInt("is_read") == 1);
        n.setCreatedAt(DateTimeUtil.parse(rs.getString("created_at")));
        return n;
    }
}
