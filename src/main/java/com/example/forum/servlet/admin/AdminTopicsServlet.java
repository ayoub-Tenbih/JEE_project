package com.example.forum.servlet.admin;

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
import java.util.ArrayList;
import java.util.List;

@WebServlet("/admin/topics")
public class AdminTopicsServlet extends HttpServlet {
    private static final int PAGE_SIZE = 20;
    private final TopicDAO topicDAO = new TopicDAO();
    private final ModuleDAO moduleDAO = new ModuleDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String moduleIdParam = req.getParameter("moduleId");
        String search = req.getParameter("q");
        List<Topic> topics;
        int totalPages = 1;
        int currentPage = 1;
        if (search != null && !search.trim().isEmpty()) {
            int moduleId = moduleIdParam != null && !moduleIdParam.isEmpty() ? Integer.parseInt(moduleIdParam) : 0;
            topics = topicDAO.searchByTitle(search.trim(), moduleId);
        } else {
            int moduleId = 0;
            if (moduleIdParam != null && !moduleIdParam.isEmpty()) {
                try {
                    moduleId = Integer.parseInt(moduleIdParam);
                } catch (NumberFormatException ignored) {}
            }
            if (moduleId > 0) {
                int total = topicDAO.countByModule(moduleId);
                totalPages = Math.max(1, (int) Math.ceil((double) total / PAGE_SIZE));
                String pageParam = req.getParameter("page");
                if (pageParam != null && !pageParam.isEmpty()) {
                    try {
                        currentPage = Math.max(1, Integer.parseInt(pageParam));
                    } catch (NumberFormatException ignored) {}
                }
                topics = topicDAO.findByModule(moduleId, currentPage, PAGE_SIZE);
            } else {
                topics = new ArrayList<>();
                for (Module m : moduleDAO.findAll()) {
                    topics.addAll(topicDAO.findByModule(m.getId(), 1, 100));
                }
                topics.sort((a, b) -> (b.getCreatedAt() != null && a.getCreatedAt() != null) ? b.getCreatedAt().compareTo(a.getCreatedAt()) : 0);
            }
        }
        List<Module> modules = moduleDAO.findAll();
        req.setAttribute("topics", topics);
        req.setAttribute("modules", modules);
        req.setAttribute("currentPage", currentPage);
        req.setAttribute("totalPages", totalPages);
        req.setAttribute("moduleIdFilter", moduleIdParam);
        req.setAttribute("search", search);
        req.setAttribute("modules", moduleDAO.findWithTopicCount());
        req.getRequestDispatcher("/WEB-INF/jsp/admin/topics.jsp").forward(req, resp);
    }
}
