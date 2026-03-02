package com.example.forum.servlet.profile;

import com.example.forum.dao.UserDAO;
import com.example.forum.model.User;
import org.mindrot.jbcrypt.BCrypt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/profile/password")
public class ChangePasswordServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/auth/login");
            return;
        }
        String oldPassword = req.getParameter("oldPassword");
        String newPassword = req.getParameter("newPassword");
        String confirmPassword = req.getParameter("confirmPassword");
        if (oldPassword == null || newPassword == null || newPassword.length() < 8 || !newPassword.equals(confirmPassword)) {
            req.getSession().setAttribute("errorMessage", "Invalid input. New password must be at least 8 characters and match confirmation.");
            resp.sendRedirect(req.getContextPath() + "/profile/edit");
            return;
        }
        User dbUser = userDAO.findById(currentUser.getId());
        if (dbUser == null || !BCrypt.checkpw(oldPassword, dbUser.getPasswordHash())) {
            req.getSession().setAttribute("errorMessage", "Current password is incorrect.");
            resp.sendRedirect(req.getContextPath() + "/profile/edit");
            return;
        }
        String newHash = BCrypt.hashpw(newPassword, BCrypt.gensalt(10));
        userDAO.updatePassword(currentUser.getId(), newHash);
        currentUser.setPasswordHash(newHash);
        req.getSession().setAttribute("successMessage", "Password changed.");
        resp.sendRedirect(req.getContextPath() + "/profile/edit");
    }
}
