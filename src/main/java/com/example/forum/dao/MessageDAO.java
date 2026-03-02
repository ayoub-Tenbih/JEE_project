package com.example.forum.dao;

import com.example.forum.config.DBConfig;
import com.example.forum.model.Message;
import com.example.forum.util.DateTimeUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MessageDAO {
    private static final Logger LOG = Logger.getLogger(MessageDAO.class.getName());

    public Message findById(int id) {
        String sql = "SELECT m.id, m.content, m.topic_id, m.author_id, u.username AS author_username, u.avatar_url AS author_avatar, m.is_accepted, m.created_at " +
                "FROM messages m LEFT JOIN users u ON m.author_id = u.id WHERE m.id = ?";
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

    public List<Message> findByTopic(int topicId) {
        List<Message> list = new ArrayList<>();
        String sql = "SELECT m.id, m.content, m.topic_id, m.author_id, u.username AS author_username, u.avatar_url AS author_avatar, m.is_accepted, m.created_at " +
                "FROM messages m LEFT JOIN users u ON m.author_id = u.id WHERE m.topic_id = ? ORDER BY m.is_accepted DESC, m.created_at ASC";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, topicId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "findByTopic failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
        return list;
    }

    public int create(Message msg) {
        String sql = "INSERT INTO messages (content, topic_id, author_id) VALUES (?, ?, ?)";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, msg.getContent());
                ps.setInt(2, msg.getTopicId());
                ps.setInt(3, msg.getAuthorId());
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

    public boolean delete(int id) {
        String sql = "DELETE FROM messages WHERE id = ?";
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

    public void acceptAnswer(int messageId, int topicId) {
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps1 = conn.prepareStatement("UPDATE messages SET is_accepted = 0 WHERE topic_id = ?")) {
                    ps1.setInt(1, topicId);
                    ps1.executeUpdate();
                }
                try (PreparedStatement ps2 = conn.prepareStatement("UPDATE messages SET is_accepted = 1 WHERE id = ?")) {
                    ps2.setInt(1, messageId);
                    ps2.executeUpdate();
                }
                try (PreparedStatement ps3 = conn.prepareStatement("UPDATE topics SET is_solved = 1, updated_at = CURRENT_TIMESTAMP WHERE id = ?")) {
                    ps3.setInt(1, topicId);
                    ps3.executeUpdate();
                }
                conn.commit();
            } catch (SQLException e) {
                if (conn != null) conn.rollback();
                throw e;
            } finally {
                if (conn != null) conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "acceptAnswer failed", e);
            throw new RuntimeException(e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    /** Returns messages for topic created after the given timestamp (for async polling). */
    public List<Message> findByTopicAfter(int topicId, String afterTimestamp) {
        List<Message> list = new ArrayList<>();
        String sql = "SELECT m.id, m.content, m.topic_id, m.author_id, u.username AS author_username, u.avatar_url AS author_avatar, m.is_accepted, m.created_at " +
                "FROM messages m LEFT JOIN users u ON m.author_id = u.id WHERE m.topic_id = ? AND m.created_at > ? ORDER BY m.created_at ASC";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, topicId);
                String after = afterTimestamp != null && !afterTimestamp.isEmpty() ? afterTimestamp.replace('T', ' ').substring(0, Math.min(19, afterTimestamp.length())) : "1970-01-01 00:00:00";
                ps.setString(2, after);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "findByTopicAfter failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
        return list;
    }

    public int countByAuthor(int authorId) {
        String sql = "SELECT COUNT(*) FROM messages WHERE author_id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, authorId);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getInt(1) : 0;
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "countByAuthor failed", e);
            return 0;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public int countAll() {
        String sql = "SELECT COUNT(*) FROM messages";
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

    public int countAcceptedByAuthor(int authorId) {
        String sql = "SELECT COUNT(*) FROM messages WHERE author_id = ? AND is_accepted = 1";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, authorId);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getInt(1) : 0;
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "countAcceptedByAuthor failed", e);
            return 0;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    public int countByTopic(int topicId) {
        String sql = "SELECT COUNT(*) FROM messages WHERE topic_id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, topicId);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getInt(1) : 0;
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "countByTopic failed", e);
            return 0;
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
    }

    private static Message mapRow(ResultSet rs) throws SQLException {
        Message m = new Message();
        m.setId(rs.getInt("id"));
        m.setContent(rs.getString("content"));
        m.setTopicId(rs.getInt("topic_id"));
        m.setAuthorId(rs.getInt("author_id"));
        m.setAuthorUsername(rs.getString("author_username"));
        m.setAuthorAvatar(rs.getString("author_avatar"));
        m.setAccepted(rs.getInt("is_accepted") == 1);
        m.setCreatedAt(DateTimeUtil.parse(rs.getString("created_at")));
        return m;
    }
}
