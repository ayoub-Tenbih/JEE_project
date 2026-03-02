package com.example.forum.dao;

import com.example.forum.config.DBConfig;
import com.example.forum.model.Module;
import com.example.forum.util.DateTimeUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ModuleDAO {
    private static final Logger LOG = Logger.getLogger(ModuleDAO.class.getName());

    public List<Module> findAll() {
        List<Module> list = new ArrayList<>();
        String sql = "SELECT id, name, description, icon, color, created_by, created_at FROM modules ORDER BY name";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "findAll failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
        return list;
    }

    public Module findById(int id) {
        String sql = "SELECT id, name, description, icon, color, created_by, created_at FROM modules WHERE id = ?";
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

    public int create(Module m) {
        String sql = "INSERT INTO modules (name, description, icon, color, created_by) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, m.getName());
                ps.setString(2, m.getDescription());
                ps.setString(3, m.getIcon());
                ps.setString(4, m.getColor());
                ps.setObject(5, m.getCreatedBy());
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

    public boolean update(Module m) {
        String sql = "UPDATE modules SET name = ?, description = ?, icon = ?, color = ? WHERE id = ?";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, m.getName());
                ps.setString(2, m.getDescription());
                ps.setString(3, m.getIcon());
                ps.setString(4, m.getColor());
                ps.setInt(5, m.getId());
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
        String sql = "DELETE FROM modules WHERE id = ?";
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

    public List<Module> findWithTopicCount() {
        List<Module> list = new ArrayList<>();
        String sql = "SELECT m.id, m.name, m.description, m.icon, m.color, m.created_by, m.created_at, COUNT(t.id) AS topic_count " +
                "FROM modules m LEFT JOIN topics t ON m.id = t.module_id GROUP BY m.id ORDER BY m.name";
        Connection conn = null;
        try {
            conn = DBConfig.getInstance().getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Module m = mapRow(rs);
                    m.setTopicCount(rs.getInt("topic_count"));
                    list.add(m);
                }
            }
        } catch (SQLException e) {
            LOG.log(Level.SEVERE, "findWithTopicCount failed", e);
        } finally {
            if (conn != null) DBConfig.getInstance().releaseConnection(conn);
        }
        return list;
    }

    private static Module mapRow(ResultSet rs) throws SQLException {
        Module m = new Module();
        m.setId(rs.getInt("id"));
        m.setName(rs.getString("name"));
        m.setDescription(rs.getString("description"));
        m.setIcon(rs.getString("icon"));
        m.setColor(rs.getString("color"));
        int cb = rs.getInt("created_by");
        m.setCreatedBy(rs.wasNull() ? null : cb);
        m.setCreatedAt(DateTimeUtil.parse(rs.getString("created_at")));
        return m;
    }
}
