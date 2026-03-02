package com.example.forum.servlet.forum;

import com.example.forum.dao.MessageDAO;
import com.example.forum.dao.TopicDAO;
import com.example.forum.model.Message;
import com.example.forum.model.Topic;
import com.example.forum.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/forum/message/accept")
public class AcceptMessageServlet extends HttpServlet {
    private final MessageDAO messageDAO = new MessageDAO();
    private final TopicDAO topicDAO = new TopicDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/auth/login");
            return;
        }
        String messageIdParam = req.getParameter("id");
        String topicIdParam = req.getParameter("topicId");
        if (messageIdParam == null || topicIdParam == null) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        int messageId;
        int topicId;
        try {
            messageId = Integer.parseInt(messageIdParam);
            topicId = Integer.parseInt(topicIdParam);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        Topic topic = topicDAO.findById(topicId);
        Message message = messageDAO.findById(messageId);
        if (topic == null || message == null || message.getTopicId() != topicId) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        boolean canAccept = currentUser.isAdmin() || topic.getAuthorId() == currentUser.getId();
        if (!canAccept) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        messageDAO.acceptAnswer(messageId, topicId);
        resp.sendRedirect(req.getContextPath() + "/forum/topic?id=" + topicId);
    }
}
