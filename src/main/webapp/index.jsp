<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
  Object user = session != null ? session.getAttribute("currentUser") : null;
  if (user != null) {
    response.sendRedirect(request.getContextPath() + "/forum/home");
  } else {
    response.sendRedirect(request.getContextPath() + "/auth/login");
  }
%>
