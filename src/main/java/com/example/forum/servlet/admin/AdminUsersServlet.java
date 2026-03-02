package com.example.forum.servlet.admin;

import com.example.forum.dao.UserDAO;
import com.example.forum.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/users")
public class AdminUsersServlet extends HttpServlet {
    private static final int PAGE_SIZE = 15;
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String search = req.getParameter("q");
        List<User> users;
        int total;
        if (search != null && !search.trim().isEmpty()) {
            users = userDAO.searchByUsername(search.trim());
            total = users.size();
        } else {
            int page = 1;
            String pageParam = req.getParameter("page");
            if (pageParam != null && !pageParam.isEmpty()) {
                try {
                    page = Math.max(1, Integer.parseInt(pageParam));
                } catch (NumberFormatException ignored) {}
            }
            users = userDAO.findAll(page, PAGE_SIZE);
            total = userDAO.countAll();
        }
        int totalPages = search == null || search.trim().isEmpty() ? (int) Math.ceil((double) total / PAGE_SIZE) : 1;
        int currentPage = 1;
        String pageParam = req.getParameter("page");
        if (pageParam != null && !pageParam.isEmpty()) {
            try {
                currentPage = Math.max(1, Integer.parseInt(pageParam));
            } catch (NumberFormatException ignored) {}
        }
        req.setAttribute("users", users);
        req.setAttribute("totalPages", totalPages);
        req.setAttribute("currentPage", currentPage);
        req.setAttribute("total", total);
        req.setAttribute("search", search);
        req.setAttribute("modules", new com.example.forum.dao.ModuleDAO().findWithTopicCount());
        req.getRequestDispatcher("/WEB-INF/jsp/admin/users.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        String idParam = req.getParameter("id");
        if ("toggle".equals(action) && idParam != null && !idParam.isEmpty()) {
            try {
                userDAO.toggleActive(Integer.parseInt(idParam));
            } catch (NumberFormatException ignored) {}
        }
        resp.sendRedirect(req.getContextPath() + "/admin/users" + (req.getParameter("q") != null ? "?q=" + req.getParameter("q") : ""));
    }
}
