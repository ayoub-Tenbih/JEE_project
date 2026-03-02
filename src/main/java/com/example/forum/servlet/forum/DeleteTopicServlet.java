package com.example.forum.servlet.forum;

import com.example.forum.dao.TopicDAO;
import com.example.forum.model.Topic;
import com.example.forum.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/forum/topic/delete")
public class DeleteTopicServlet extends HttpServlet {
    private final TopicDAO topicDAO = new TopicDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/auth/login");
            return;
        }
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
        boolean canDelete = currentUser.isAdmin() || topic.getAuthorId() == currentUser.getId();
        if (!canDelete) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        topicDAO.delete(topicId);
        req.getSession().setAttribute("successMessage", "Topic deleted.");
        resp.sendRedirect(req.getContextPath() + "/forum/module?id=" + topic.getModuleId());
    }
}
