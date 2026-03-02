package com.example.forum.servlet.profile;

import com.example.forum.dao.UserDAO;
import com.example.forum.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/profile/edit")
public class EditProfileServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/auth/login?redirect=/profile/edit");
            return;
        }
        req.setAttribute("user", currentUser);
        req.setAttribute("modules", new com.example.forum.dao.ModuleDAO().findWithTopicCount());
        req.getRequestDispatcher("/WEB-INF/jsp/profile/editProfile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/auth/login");
            return;
        }
        String bio = req.getParameter("bio");
        String avatarUrl = req.getParameter("avatarUrl");
        currentUser.setBio(bio != null ? bio.trim() : null);
        currentUser.setAvatarUrl(avatarUrl != null && !avatarUrl.trim().isEmpty() ? avatarUrl.trim() : null);
        userDAO.update(currentUser);
        req.getSession().setAttribute("currentUser", currentUser);
        req.getSession().setAttribute("successMessage", "Profile updated.");
        resp.sendRedirect(req.getContextPath() + "/profile?id=" + currentUser.getId());
    }
}
