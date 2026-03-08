package com.example.forum.servlet.forum;

import com.example.forum.dao.MessageDAO;
import com.example.forum.dao.NotificationDAO;
import com.example.forum.dao.TopicDAO;
import com.example.forum.model.Message;
import com.example.forum.model.Notification;
import com.example.forum.model.Topic;
import com.example.forum.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/forum/topic")
public class TopicServlet extends HttpServlet {
    private final TopicDAO topicDAO = new TopicDAO();
    private final MessageDAO messageDAO = new MessageDAO();
    private final NotificationDAO notificationDAO = new NotificationDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        int topicId;
        try {
            topicId = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        Topic topic = topicDAO.findById(topicId);
        if (topic == null) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        topicDAO.incrementViews(topicId);
        topic.setViews(topic.getViews() + 1);
        List<Message> messages = messageDAO.findByTopic(topicId);
        String lastMessageTimestamp = "";
        if (!messages.isEmpty() && messages.get(messages.size() - 1).getCreatedAt() != null) {
            lastMessageTimestamp = com.example.forum.util.DateTimeUtil.format(messages.get(messages.size() - 1).getCreatedAt());
        }
        List<Topic> moduleTopics = topicDAO.findByModule(topic.getModuleId(), 1, 50);
        req.setAttribute("topic", topic);
        req.setAttribute("messages", messages);
        req.setAttribute("moduleTopics", moduleTopics);
        req.setAttribute("lastMessageTimestamp", lastMessageTimestamp);
        req.setAttribute("modules", new com.example.forum.dao.ModuleDAO().findWithTopicCount());
        req.getRequestDispatcher("/WEB-INF/jsp/forum/topic.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/auth/login?redirect=" + req.getRequestURI() + "?id=" + req.getParameter("id"));
            return;
        }
        String idParam = req.getParameter("id");
        String content = req.getParameter("content");
        if (idParam == null || idParam.isEmpty() || content == null || content.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        int topicId;
        try {
            topicId = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        Topic topic = topicDAO.findById(topicId);
        if (topic == null) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        Message msg = new Message();
        msg.setTopicId(topicId);
        msg.setAuthorId(currentUser.getId());
        msg.setContent(content.trim());
        messageDAO.create(msg);

        if (topic.getAuthorId() != currentUser.getId()) {
            Notification n = new Notification();
            n.setUserId(topic.getAuthorId());
            n.setMessage(currentUser.getUsername() + " replied to your topic: " + topic.getTitle());
            n.setLink(req.getContextPath() + "/forum/topic?id=" + topicId);
            notificationDAO.create(n);
        }
        resp.sendRedirect(req.getContextPath() + "/forum/topic?id=" + topicId);
    }
}
