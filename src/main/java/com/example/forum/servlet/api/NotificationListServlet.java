package com.example.forum.servlet.api;

import com.example.forum.dao.NotificationDAO;
import com.example.forum.model.Notification;
import com.example.forum.model.User;
import com.example.forum.util.DateTimeUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@WebServlet("/api/notifications/list")
public class NotificationListServlet extends HttpServlet {
    private final NotificationDAO notificationDAO = new NotificationDAO();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        boolean unreadOnly = "true".equalsIgnoreCase(req.getParameter("unreadOnly"));
        List<Notification> list = notificationDAO.findByUser(currentUser.getId(), unreadOnly);
        List<Map<String, Object>> items = list.stream().map(n -> {
            Map<String, Object> m = new HashMap<>();
            m.put("id", n.getId());
            m.put("message", n.getMessage());
            m.put("link", n.getLink());
            m.put("isRead", n.isRead());
            m.put("createdAt", n.getCreatedAt() != null ? DateTimeUtil.format(n.getCreatedAt()) : null);
            return m;
        }).collect(Collectors.toList());
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        objectMapper.writeValue(resp.getWriter(), items);
    }
}
