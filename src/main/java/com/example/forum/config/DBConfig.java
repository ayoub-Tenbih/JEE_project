package com.example.forum.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public class DBConfig {
    private static final String JDBC_URL;
    private static final int POOL_SIZE = 10;

    static {
        String dbPath = System.getProperty("user.home") + "/.forum-app/forum.db";
        String envDb = System.getenv("FORUM_DB_PATH");
        if (envDb != null && !envDb.isEmpty()) {
            dbPath = envDb;
        }
        JDBC_URL = "jdbc:sqlite:" + dbPath;
        try {
            java.io.File f = new java.io.File(dbPath);
            if (f.getParentFile() != null && !f.getParentFile().exists()) {
                f.getParentFile().mkdirs();
            }
        } catch (Exception ignored) {}
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("SQLite JDBC driver not found", e);
        }
    }

    private static volatile DBConfig instance;
    private final List<Connection> pool = new ArrayList<>();
    private final ReentrantLock lock = new ReentrantLock();

    private DBConfig() {
        for (int i = 0; i < POOL_SIZE; i++) {
            try {
                pool.add(createConnection());
            } catch (SQLException e) {
                throw new RuntimeException("Failed to create connection pool", e);
            }
        }
    }

    public static DBConfig getInstance() {
        if (instance == null) {
            synchronized (DBConfig.class) {
                if (instance == null) {
                    instance = new DBConfig();
                }
            }
        }
        return instance;
    }

    private Connection createConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(JDBC_URL);
        conn.setAutoCommit(true);
        return conn;
    }

    public Connection getConnection() throws SQLException {
        lock.lock();
        try {
            if (!pool.isEmpty()) {
                return pool.remove(pool.size() - 1);
            }
        } finally {
            lock.unlock();
        }
        return createConnection();
    }

    public void releaseConnection(Connection conn) {
        if (conn == null) return;
        try {
            if (conn.isClosed()) return;
        } catch (SQLException e) {
            return;
        }
        lock.lock();
        try {
            if (pool.size() < POOL_SIZE) {
                pool.add(conn);
                return;
            }
        } finally {
            lock.unlock();
        }
        try {
            conn.close();
        } catch (SQLException ignored) {}
    }

    public static String getJdbcUrl() {
        return JDBC_URL;
    }
}
