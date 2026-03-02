package com.example.forum.filter;

import com.example.forum.model.User;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.logging.Logger;

public class RoleFilter extends HttpFilter {
    private static final Logger LOG = Logger.getLogger(RoleFilter.class.getName());

    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws IOException, ServletException {
        HttpSession session = req.getSession(false);
        String username = session != null && session.getAttribute("currentUser") != null
                ? ((User) session.getAttribute("currentUser")).getUsername()
                : "anonymous";
        LOG.info(String.format("[%s] %s %s - %s", new java.util.Date(), username, req.getMethod(), req.getRequestURI()));
        chain.doFilter(req, res);
    }
}
