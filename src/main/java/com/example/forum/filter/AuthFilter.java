package com.example.forum.filter;

import com.example.forum.model.User;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public class AuthFilter extends HttpFilter {

    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws IOException, ServletException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            String path = req.getRequestURI();
            if (path != null && req.getContextPath() != null && !req.getContextPath().isEmpty() && path.startsWith(req.getContextPath())) {
                path = path.substring(req.getContextPath().length());
            }
            if (path == null) path = "/";
            if (path.startsWith("/api/")) {
                res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
            String uri = path.isEmpty() ? "/" : path;
            if (req.getQueryString() != null) uri += "?" + req.getQueryString();
            try {
                res.sendRedirect(req.getContextPath() + "/auth/login?redirect=" + java.net.URLEncoder.encode(uri, "UTF-8"));
            } catch (java.io.UnsupportedEncodingException e) {
                res.sendRedirect(req.getContextPath() + "/auth/login");
            }
            return;
        }
        chain.doFilter(req, res);
    }
}
