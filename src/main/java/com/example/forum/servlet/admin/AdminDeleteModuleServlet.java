package com.example.forum.servlet.admin;

import com.example.forum.dao.ModuleDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin/modules/delete")
public class AdminDeleteModuleServlet extends HttpServlet {
    private final ModuleDAO moduleDAO = new ModuleDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/admin/modules");
            return;
        }
        try {
            moduleDAO.delete(Integer.parseInt(idParam));
        } catch (NumberFormatException ignored) {}
        req.getSession().setAttribute("successMessage", "Module deleted.");
        resp.sendRedirect(req.getContextPath() + "/admin/modules");
    }
}
