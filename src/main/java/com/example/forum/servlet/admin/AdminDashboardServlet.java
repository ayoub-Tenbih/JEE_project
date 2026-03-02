package com.example.forum.servlet.admin;

import com.example.forum.dao.MessageDAO;
import com.example.forum.dao.ModuleDAO;
import com.example.forum.dao.TopicDAO;
import com.example.forum.dao.UserDAO;
import com.example.forum.model.Topic;
import com.example.forum.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();
    private final ModuleDAO moduleDAO = new ModuleDAO();
    private final TopicDAO topicDAO = new TopicDAO();
    private final MessageDAO messageDAO = new MessageDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int usersCount = userDAO.countAll();
        int modulesCount = moduleDAO.findAll().size();
        int topicsCount = 0;
        for (var m : moduleDAO.findWithTopicCount()) topicsCount += m.getTopicCount();
        int messagesCount = messageDAO.countAll();
        List<User> recentUsers = userDAO.findAll(1, 10);
        List<Topic> recentTopics = topicDAO.findRecent(10);
        req.setAttribute("usersCount", usersCount);
        req.setAttribute("modulesCount", modulesCount);
        req.setAttribute("topicsCount", topicsCount);
        req.setAttribute("messagesCount", messagesCount);
        req.setAttribute("recentUsers", recentUsers);
        req.setAttribute("recentTopics", recentTopics);
        req.setAttribute("modules", moduleDAO.findWithTopicCount());
        req.getRequestDispatcher("/WEB-INF/jsp/admin/dashboard.jsp").forward(req, resp);
    }
}
