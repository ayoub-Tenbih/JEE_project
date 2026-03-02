package com.example.forum.servlet.profile;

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

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();
    private final TopicDAO topicDAO = new TopicDAO();
    private final MessageDAO messageDAO = new MessageDAO();
    private final ModuleDAO moduleDAO = new ModuleDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        int userId;
        try {
            userId = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        User profileUser = userDAO.findById(userId);
        if (profileUser == null) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        List<Topic> userTopics = topicDAO.findByAuthorId(userId, 50);
        int topicCount = userTopics.size();
        int messageCount = messageDAO.countByAuthor(userId);
        int acceptedCount = messageDAO.countAcceptedByAuthor(userId);
        req.setAttribute("profileUser", profileUser);
        req.setAttribute("userTopics", userTopics);
        req.setAttribute("topicCount", topicCount);
        req.setAttribute("messageCount", messageCount);
        req.setAttribute("acceptedCount", acceptedCount);
        req.setAttribute("modules", moduleDAO.findWithTopicCount());
        req.getRequestDispatcher("/WEB-INF/jsp/profile/profile.jsp").forward(req, resp);
    }
}
