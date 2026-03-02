package com.example.forum.servlet.forum;

import com.example.forum.dao.ModuleDAO;
import com.example.forum.dao.TopicDAO;
import com.example.forum.model.Module;
import com.example.forum.model.Topic;
import com.example.forum.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/forum/topic/new")
public class NewTopicServlet extends HttpServlet {
    private final ModuleDAO moduleDAO = new ModuleDAO();
    private final TopicDAO topicDAO = new TopicDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Module> modules = moduleDAO.findAll();
        req.setAttribute("modules", modules);
        String moduleIdParam = req.getParameter("moduleId");
        if (moduleIdParam != null && !moduleIdParam.isEmpty()) {
            try {
                req.setAttribute("selectedModuleId", Integer.parseInt(moduleIdParam));
            } catch (NumberFormatException ignored) {}
        }
        req.getRequestDispatcher("/WEB-INF/jsp/forum/newTopic.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/auth/login?redirect=/forum/topic/new");
            return;
        }
        String title = req.getParameter("title");
        String content = req.getParameter("content");
        String moduleIdParam = req.getParameter("moduleId");
        if (title == null || title.trim().isEmpty() || content == null || content.trim().isEmpty() || moduleIdParam == null || moduleIdParam.isEmpty()) {
            req.setAttribute("errorMessage", "Title, content and module are required.");
            req.setAttribute("title", title);
            req.setAttribute("content", content);
            req.setAttribute("modules", moduleDAO.findAll());
        req.setAttribute("selectedModuleId", moduleIdParam);
        req.setAttribute("modules", moduleDAO.findAll());
        req.getRequestDispatcher("/WEB-INF/jsp/forum/newTopic.jsp").forward(req, resp);
            return;
        }
        int moduleId;
        try {
            moduleId = Integer.parseInt(moduleIdParam);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        if (moduleDAO.findById(moduleId) == null) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        Topic topic = new Topic();
        topic.setTitle(title.trim());
        topic.setContent(content.trim());
        topic.setModuleId(moduleId);
        topic.setAuthorId(currentUser.getId());
        int id = topicDAO.create(topic);
        resp.sendRedirect(req.getContextPath() + "/forum/topic?id=" + id);
    }
}
