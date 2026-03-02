package com.example.forum.servlet.admin;

import com.example.forum.dao.ModuleDAO;
import com.example.forum.model.Module;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/modules/edit")
public class AdminEditModuleServlet extends HttpServlet {
    private final ModuleDAO moduleDAO = new ModuleDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/admin/modules");
            return;
        }
        int id;
        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/modules");
            return;
        }
        Module module = moduleDAO.findById(id);
        if (module == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/modules");
            return;
        }
        req.setAttribute("module", module);
        req.setAttribute("modules", new com.example.forum.dao.ModuleDAO().findWithTopicCount());
        req.getRequestDispatcher("/WEB-INF/jsp/admin/editModule.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/admin/modules");
            return;
        }
        int id;
        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/modules");
            return;
        }
        Module module = moduleDAO.findById(id);
        if (module == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/modules");
            return;
        }
        String name = req.getParameter("name");
        String description = req.getParameter("description");
        String icon = req.getParameter("icon");
        String color = req.getParameter("color");
        if (name != null && !name.trim().isEmpty()) {
            module.setName(name.trim());
            module.setDescription(description != null ? description.trim() : null);
            module.setIcon(icon != null ? icon.trim() : module.getIcon());
            module.setColor(color != null && !color.trim().isEmpty() ? color.trim() : module.getColor());
            moduleDAO.update(module);
        }
        req.getSession().setAttribute("successMessage", "Module updated.");
        resp.sendRedirect(req.getContextPath() + "/admin/modules");
    }
}
