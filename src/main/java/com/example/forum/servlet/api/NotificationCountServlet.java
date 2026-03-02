package com.example.forum.servlet.api;

import com.example.forum.dao.NotificationDAO;
import com.example.forum.model.User;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

@WebServlet("/api/notifications/count")
public class NotificationCountServlet extends HttpServlet {
    private final NotificationDAO notificationDAO = new NotificationDAO();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        int count = 0;
        if (currentUser != null) {
            count = notificationDAO.countUnread(currentUser.getId());
        }
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        objectMapper.writeValue(resp.getWriter(), Map.of("count", count));
    }
}
