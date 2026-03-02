package com.example.forum.servlet.auth;

import com.example.forum.dao.UserDAO;
import com.example.forum.model.User;
import com.example.forum.model.UserRole;
import org.mindrot.jbcrypt.BCrypt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/auth/register")
public class RegisterServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/auth/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");
        List<String> errors = new ArrayList<>();

        if (username == null || username.trim().length() < 2) {
            errors.add("Username must be at least 2 characters.");
        }
        if (email == null || email.trim().isEmpty()) {
            errors.add("Email is required.");
        }
        if (password == null || password.length() < 8) {
            errors.add("Password must be at least 8 characters.");
        }
        if (!password.equals(confirmPassword)) {
            errors.add("Passwords do not match.");
        }
        if (username != null && userDAO.findByUsername(username.trim()) != null) {
            errors.add("Username already taken.");
        }
        if (email != null && userDAO.findByEmail(email.trim()) != null) {
            errors.add("Email already registered.");
        }

        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            req.setAttribute("username", username);
            req.setAttribute("email", email);
            req.getRequestDispatcher("/WEB-INF/jsp/auth/register.jsp").forward(req, resp);
            return;
        }

        User user = new User();
        user.setUsername(username.trim());
        user.setEmail(email.trim());
        user.setPasswordHash(BCrypt.hashpw(password, BCrypt.gensalt(10)));
        user.setRole(UserRole.STUDENT);
        user.setActive(true);
        int id = userDAO.create(user);
        user.setId(id);

        HttpSession session = req.getSession(true);
        session.setAttribute("currentUser", user);
        session.setAttribute("successMessage", "Registration successful. Welcome!");
        resp.sendRedirect(req.getContextPath() + "/forum/home");
    }
}
