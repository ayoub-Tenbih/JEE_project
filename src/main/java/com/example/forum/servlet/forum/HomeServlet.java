package com.example.forum.servlet.forum;

import com.example.forum.dao.MessageDAO;
import com.example.forum.dao.ModuleDAO;
import com.example.forum.dao.TopicDAO;
import com.example.forum.dao.UserDAO;
import com.example.forum.model.Module;
import com.example.forum.model.Topic;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/forum/home")
public class HomeServlet extends HttpServlet {
    private final ModuleDAO moduleDAO = new ModuleDAO();
    private final TopicDAO topicDAO = new TopicDAO();
    private final UserDAO userDAO = new UserDAO();
    private final MessageDAO messageDAO = new MessageDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Module> modules = moduleDAO.findWithTopicCount();
        List<Topic> recentTopics = topicDAO.findRecent(10);
        int totalTopics = 0;
        for (Module m : modules) totalTopics += m.getTopicCount();
        int totalUsers = userDAO.countAll();
        int totalMessages = messageDAO.countAll();
        req.setAttribute("modules", modules);
        req.setAttribute("recentTopics", recentTopics);
        req.setAttribute("totalTopics", totalTopics);
        req.setAttribute("totalModules", modules.size());
        req.setAttribute("totalUsers", totalUsers);
        req.setAttribute("totalMessages", totalMessages);
        req.getRequestDispatcher("/WEB-INF/jsp/forum/home.jsp").forward(req, resp);
    }
}
