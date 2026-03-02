package com.example.forum.servlet.admin;

import com.example.forum.dao.ModuleDAO;
import com.example.forum.model.Module;
import com.example.forum.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/modules")
public class AdminModulesServlet extends HttpServlet {
    private final ModuleDAO moduleDAO = new ModuleDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("modules", moduleDAO.findWithTopicCount());
        req.getRequestDispatcher("/WEB-INF/jsp/admin/modules.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/auth/login");
            return;
        }
        String name = req.getParameter("name");
        String description = req.getParameter("description");
        String icon = req.getParameter("icon");
        String color = req.getParameter("color");
        if (name != null && !name.trim().isEmpty()) {
            Module m = new Module();
            m.setName(name.trim());
            m.setDescription(description != null ? description.trim() : null);
            m.setIcon(icon != null && !icon.trim().isEmpty() ? icon.trim() : "📁");
            m.setColor(color != null && !color.trim().isEmpty() ? color.trim() : "#6366f1");
            m.setCreatedBy(currentUser.getId());
            moduleDAO.create(m);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/modules");
    }
}
