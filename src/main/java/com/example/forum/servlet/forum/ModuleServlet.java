package com.example.forum.servlet.forum;

import com.example.forum.dao.ModuleDAO;
import com.example.forum.dao.TopicDAO;
import com.example.forum.model.Module;
import com.example.forum.model.Topic;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/forum/module")
public class ModuleServlet extends HttpServlet {
    private static final int PAGE_SIZE = 10;
    private final ModuleDAO moduleDAO = new ModuleDAO();
    private final TopicDAO topicDAO = new TopicDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        int moduleId;
        try {
            moduleId = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        Module module = moduleDAO.findById(moduleId);
        if (module == null) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        int page = 1;
        String pageParam = req.getParameter("page");
        if (pageParam != null && !pageParam.isEmpty()) {
            try {
                page = Math.max(1, Integer.parseInt(pageParam));
            } catch (NumberFormatException ignored) {}
        }
        int totalTopics = topicDAO.countByModule(moduleId);
        int totalPages = (int) Math.ceil((double) totalTopics / PAGE_SIZE);
        List<Topic> topics = topicDAO.findByModule(moduleId, page, PAGE_SIZE);
        module.setTopicCount(totalTopics);
        req.setAttribute("module", module);
        req.setAttribute("topics", topics);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPages", totalPages);
        req.setAttribute("totalTopics", totalTopics);
        req.setAttribute("modules", moduleDAO.findWithTopicCount());
        req.getRequestDispatcher("/WEB-INF/jsp/forum/module.jsp").forward(req, resp);
    }
}
