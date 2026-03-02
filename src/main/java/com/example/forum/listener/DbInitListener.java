package com.example.forum.listener;

import com.example.forum.config.DBConfig;
import org.mindrot.jbcrypt.BCrypt;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.Statement;
import java.util.stream.Collectors;

@WebListener
public class DbInitListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("schema.sql")) {
            if (is == null) return;
            String sql = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))
                    .lines().collect(Collectors.joining("\n"));
            // Strip full-line comments so that segments never start with "--" and get skipped
            sql = sql.lines()
                    .filter(line -> !line.trim().startsWith("--"))
                    .collect(Collectors.joining("\n"));
            String[] statements = sql.split(";");
            DBConfig db = DBConfig.getInstance();
            Connection conn = db.getConnection();
            try {
                try (Statement st = conn.createStatement()) {
                    for (String stmt : statements) {
                        String s = stmt.trim();
                        if (s.isEmpty()) continue;
                        st.execute(s);
                    }
                }
                // Ensure admin user has correct bcrypt password (admin123)
                String hash = BCrypt.hashpw("admin123", BCrypt.gensalt(10));
                try (var ps = conn.prepareStatement(
                        "UPDATE users SET password_hash = ? WHERE username = 'admin' AND (password_hash IS NULL OR password_hash = '' OR password_hash LIKE '%placeholder%')")) {
                    ps.setString(1, hash);
                    ps.executeUpdate();
                }
            } finally {
                db.releaseConnection(conn);
            }
        } catch (Exception e) {
            throw new RuntimeException("DB init failed", e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {}
}
