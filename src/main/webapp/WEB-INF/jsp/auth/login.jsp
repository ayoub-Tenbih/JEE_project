<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%-- Header first so ?lang= is applied before any fmt:message --%>
<t:header titleKey="auth.signin"/>
<t:navbar/>
<div style="min-height:calc(100vh - 120px);display:flex;align-items:center;justify-content:center;padding:24px;">
    <div class="glass-card animate-in" style="max-width:400px;width:100%;">
        <h1 style="margin-bottom:24px;font-size:1.75rem;"><fmt:message key="auth.signin"/></h1>
        <c:if test="${not empty errorMessage}">
            <div style="background:rgba(239,68,68,0.15);border:1px solid rgba(239,68,68,0.3);color:var(--danger);padding:12px;border-radius:10px;margin-bottom:20px;">
                <c:out value="${errorMessage}"/>
            </div>
        </c:if>
        <form method="post" action="${pageContext.request.contextPath}/auth/login">
            <c:if test="${not empty param.redirect}">
                <input type="hidden" name="redirect" value="<c:out value="${param.redirect}"/>">
            </c:if>
            <div class="form-group">
                <label class="form-label" for="email"><fmt:message key="auth.email"/></label>
                <input type="email" id="email" name="email" class="form-input" required placeholder="you@example.com" value="<c:out value="${param.email}"/>">
            </div>
            <div class="form-group">
                <label class="form-label" for="password"><fmt:message key="auth.password"/></label>
                <input type="password" id="password" name="password" class="form-input" required>
            </div>
            <div class="form-group" style="margin-bottom:24px;">
                <label style="display:flex;align-items:center;gap:8px;cursor:pointer;">
                    <input type="checkbox" name="remember" value="1">
                    <span class="form-label" style="margin:0;"><fmt:message key="auth.remember"/></span>
                </label>
            </div>
            <button type="submit" class="btn btn-primary" style="width:100%;"><fmt:message key="auth.signin"/></button>
        </form>
        <p style="margin-top:20px;color:var(--text-secondary);font-size:0.9rem;">
            <fmt:message key="auth.noAccount"/> <a href="${pageContext.request.contextPath}/auth/register" style="color:var(--accent);"><fmt:message key="auth.createAccount"/></a>
        </p>
    </div>
</div>
<t:footer/>
