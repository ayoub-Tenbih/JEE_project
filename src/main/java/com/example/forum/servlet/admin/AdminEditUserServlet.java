package com.example.forum.servlet.admin;

import com.example.forum.dao.UserDAO;
import com.example.forum.model.User;
import com.example.forum.model.UserRole;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/users/edit")
public class AdminEditUserServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/admin/users");
            return;
        }
        int id;
        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/users");
            return;
        }
        User user = userDAO.findById(id);
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/users");
            return;
        }
        req.setAttribute("editUser", user);
        req.setAttribute("modules", new com.example.forum.dao.ModuleDAO().findWithTopicCount());
        req.getRequestDispatcher("/WEB-INF/jsp/admin/editUser.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/admin/users");
            return;
        }
        int id;
        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/users");
            return;
        }
        User user = userDAO.findById(id);
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/users");
            return;
        }
        String roleStr = req.getParameter("role");
        String[] activeVals = req.getParameterValues("isActive");
        boolean active = activeVals != null && java.util.Arrays.asList(activeVals).contains("true");
        if (roleStr != null && ("STUDENT".equals(roleStr) || "ADMIN".equals(roleStr))) {
            user.setRole(UserRole.valueOf(roleStr));
        }
        user.setActive(active);
        userDAO.update(user);
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser != null && currentUser.getId() == id) {
            req.getSession().setAttribute("currentUser", user);
        }
        req.getSession().setAttribute("successMessage", "User updated.");
        resp.sendRedirect(req.getContextPath() + "/admin/users");
    }
}
