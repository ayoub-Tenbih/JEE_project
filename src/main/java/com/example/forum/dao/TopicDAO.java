package com.example.forum.dao;

import com.example.forum.config.DBConfig;
import com.example.forum.model.Topic;
import com.example.forum.util.DateTimeUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TopicDAO {
    private static final Logger LOG = Logger.getLogger(TopicDAO.class.getName());

    public List<Topic> findByModule(int moduleId, int page, int size) {
        List<Topic> list = new ArrayList<>();
        String sql = "SELECT t.id, t.title, t.content, t.module_id, m.name AS module_name, t.author_id, u.username AS author_username, " +
                "t.is_solved, t.views, t.created_at, (SELECT COUNT(*) FROM messages WHERE topic_id = t.id) AS message_count " +
                "FROM topics t JOIN modules m ON t.module_id = m.id LEFT JOIN users u ON t.author_id = u.id " +
                "WHERE t.module_id = ? ORDER BY t.updated_at DESC, t.created_at DESC LIMIT ? OFFSET ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, moduleId);
                ps.setInt(2, size);
                ps.setInt(3, (page - 1) * size);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "findByModule failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
        return list;
    }

    public Topic findById(int id) {
        String sql = "SELECT t.id, t.title, t.content, t.module_id, m.name AS module_name, t.author_id, u.username AS author_username, " +
                "t.is_solved, t.views, t.created_at, (SELECT COUNT(*) FROM messages WHERE topic_id = t.id) AS message_count " +
                "FROM topics t JOIN modules m ON t.module_id = m.id LEFT JOIN users u ON t.author_id = u.id WHERE t.id = ?";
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

    public int create(Topic t) {
        String sql = "INSERT INTO topics (title, content, module_id, author_id) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, t.getTitle());
                ps.setString(2, t.getContent());
                ps.setInt(3, t.getModuleId());
                ps.setInt(4, t.getAuthorId());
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

    public boolean update(Topic t) {
        String sql = "UPDATE topics SET title = ?, content = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, t.getTitle());
                ps.setString(2, t.getContent());
                ps.setInt(3, t.getId());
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
        String sql = "DELETE FROM topics WHERE id = ?";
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

    public void incrementViews(int id) {
        String sql = "UPDATE topics SET views = views + 1 WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "incrementViews failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public boolean markSolved(int id) {
        String sql = "UPDATE topics SET is_solved = 1, updated_at = CURRENT_TIMESTAMP WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "markSolved failed", e);
            return false;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public List<Topic> findRecent(int limit) {
        List<Topic> list = new ArrayList<>();
        String sql = "SELECT t.id, t.title, t.content, t.module_id, m.name AS module_name, t.author_id, u.username AS author_username, " +
                "t.is_solved, t.views, t.created_at, (SELECT COUNT(*) FROM messages WHERE topic_id = t.id) AS message_count " +
                "FROM topics t JOIN modules m ON t.module_id = m.id LEFT JOIN users u ON t.author_id = u.id " +
                "ORDER BY t.created_at DESC LIMIT ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, limit);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "findRecent failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
        return list;
    }

    public List<Topic> searchByTitle(String q, int moduleId) {
        List<Topic> list = new ArrayList<>();
        String sql;
        if (moduleId <= 0) {
            sql = "SELECT t.id, t.title, t.content, t.module_id, m.name AS module_name, t.author_id, u.username AS author_username, " +
                    "t.is_solved, t.views, t.created_at, (SELECT COUNT(*) FROM messages WHERE topic_id = t.id) AS message_count " +
                    "FROM topics t JOIN modules m ON t.module_id = m.id LEFT JOIN users u ON t.author_id = u.id " +
                    "WHERE t.title LIKE ? ORDER BY t.created_at DESC LIMIT 50";
        } else {
            sql = "SELECT t.id, t.title, t.content, t.module_id, m.name AS module_name, t.author_id, u.username AS author_username, " +
                    "t.is_solved, t.views, t.created_at, (SELECT COUNT(*) FROM messages WHERE topic_id = t.id) AS message_count " +
                    "FROM topics t JOIN modules m ON t.module_id = m.id LEFT JOIN users u ON t.author_id = u.id " +
                    "WHERE t.title LIKE ? AND t.module_id = ? ORDER BY t.created_at DESC LIMIT 50";
        }
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, "%" + (q != null ? q.trim() : "") + "%");
                if (moduleId > 0) ps.setInt(2, moduleId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "searchByTitle failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
        return list;
    }

    public List<Topic> findByAuthorId(int authorId, int limit) {
        List<Topic> list = new ArrayList<>();
        String sql = "SELECT t.id, t.title, t.content, t.module_id, m.name AS module_name, t.author_id, u.username AS author_username, " +
                "t.is_solved, t.views, t.created_at, (SELECT COUNT(*) FROM messages WHERE topic_id = t.id) AS message_count " +
                "FROM topics t JOIN modules m ON t.module_id = m.id LEFT JOIN users u ON t.author_id = u.id " +
                "WHERE t.author_id = ? ORDER BY t.created_at DESC LIMIT ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, authorId);
                ps.setInt(2, limit);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "findByAuthorId failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
        return list;
    }

    public int countByModule(int moduleId) {
        String sql = "SELECT COUNT(*) FROM topics WHERE module_id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, moduleId);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getInt(1) : 0;
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "countByModule failed", e);
            return 0;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    private static Topic mapRow(ResultSet rs) throws SQLException {
        Topic t = new Topic();
        t.setId(rs.getInt("id"));
        t.setTitle(rs.getString("title"));
        t.setContent(rs.getString("content"));
        t.setModuleId(rs.getInt("module_id"));
        t.setModuleName(rs.getString("module_name"));
        t.setAuthorId(rs.getInt("author_id"));
        t.setAuthorUsername(rs.getString("author_username"));
        t.setSolved(rs.getInt("is_solved") == 1);
        t.setViews(rs.getInt("views"));
        t.setMessageCount(rs.getInt("message_count"));
        t.setCreatedAt(DateTimeUtil.parse(rs.getString("created_at")));
        return t;
    }
}
