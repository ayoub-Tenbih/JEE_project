package com.example.forum.servlet.api;

import com.example.forum.dao.MessageDAO;
import com.example.forum.model.Message;
import com.example.forum.util.DateTimeUtil;
import com.example.forum.model.User;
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

@WebServlet("/api/topic/messages")
public class TopicMessagesServlet extends HttpServlet {
    private final MessageDAO messageDAO = new MessageDAO();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User currentUser = (User) req.getSession().getAttribute("currentUser");
        if (currentUser == null) {
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        String topicIdParam = req.getParameter("topicId");
        String afterParam = req.getParameter("after");
        if (topicIdParam == null || topicIdParam.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        int topicId;
        try {
            topicId = Integer.parseInt(topicIdParam);
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        String after = afterParam != null && !afterParam.isEmpty() ? afterParam : "1970-01-01 00:00:00";
        List<Message> messages = messageDAO.findByTopicAfter(topicId, after);
        List<Map<String, Object>> items = messages.stream().map(m -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", m.getId());
            map.put("content", m.getContent());
            map.put("topicId", m.getTopicId());
            map.put("authorId", m.getAuthorId());
            map.put("authorUsername", m.getAuthorUsername());
            map.put("authorAvatar", m.getAuthorAvatar());
            map.put("isAccepted", m.isAccepted());
            map.put("createdAt", m.getCreatedAt() != null ? DateTimeUtil.format(m.getCreatedAt()) : null);
            return map;
        }).collect(Collectors.toList());
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        objectMapper.writeValue(resp.getWriter(), items);
    }
}
