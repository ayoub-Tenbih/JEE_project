package com.example.forum.servlet.forum;

import com.example.forum.dao.MessageDAO;
import com.example.forum.model.Message;
import com.example.forum.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/forum/message/delete")
public class DeleteMessageServlet extends HttpServlet {
    private final MessageDAO messageDAO = new MessageDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/auth/login");
            return;
        }
        String idParam = req.getParameter("id");
        String topicIdParam = req.getParameter("topicId");
        if (idParam == null || idParam.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        int messageId;
        try {
            messageId = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        Message target = messageDAO.findById(messageId);
        if (target == null) {
            resp.sendRedirect(req.getContextPath() + "/forum/home");
            return;
        }
        boolean canDelete = currentUser.isAdmin() || target.getAuthorId() == currentUser.getId();
        if (!canDelete) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        int topicId = target.getTopicId();
        messageDAO.delete(messageId);
        resp.sendRedirect(req.getContextPath() + "/forum/topic?id=" + topicId);
    }
}
