<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header titleKey="auth.createAccount"/>
<t:navbar/>
<div style="min-height:calc(100vh - 120px);display:flex;align-items:center;justify-content:center;padding:24px;">
    <div class="glass-card animate-in" style="max-width:420px;width:100%;">
        <h1 style="margin-bottom:24px;font-size:1.75rem;"><fmt:message key="auth.createAccount"/></h1>
        <c:if test="${not empty errors}">
            <div style="background:rgba(239,68,68,0.15);border:1px solid rgba(239,68,68,0.3);color:var(--danger);padding:12px;border-radius:10px;margin-bottom:20px;">
                <ul style="margin:0;padding-left:20px;">
                    <c:forEach items="${errors}" var="err"><li><c:out value="${err}"/></li></c:forEach>
                </ul>
            </div>
        </c:if>
        <form method="post" action="${pageContext.request.contextPath}/auth/register">
            <div class="form-group">
                <label class="form-label" for="username"><fmt:message key="auth.username"/></label>
                <input type="text" id="username" name="username" class="form-input" required minlength="2" placeholder="johndoe" value="<c:out value="${username}"/>">
            </div>
            <div class="form-group">
                <label class="form-label" for="email"><fmt:message key="auth.email"/></label>
                <input type="email" id="email" name="email" class="form-input" required placeholder="you@example.com" value="<c:out value="${email}"/>">
            </div>
            <div class="form-group">
                <label class="form-label" for="password"><fmt:message key="auth.passwordMin"/></label>
                <input type="password" id="password" name="password" class="form-input" required minlength="8">
            </div>
            <div class="form-group">
                <label class="form-label" for="confirmPassword"><fmt:message key="auth.confirmPassword"/></label>
                <input type="password" id="confirmPassword" name="confirmPassword" class="form-input" required minlength="8">
            </div>
            <button type="submit" class="btn btn-primary" style="width:100%;"><fmt:message key="auth.createAccount"/></button>
        </form>
        <p style="margin-top:20px;color:var(--text-secondary);font-size:0.9rem;">
            <fmt:message key="auth.hasAccount"/> <a href="${pageContext.request.contextPath}/auth/login" style="color:var(--accent);"><fmt:message key="auth.signin"/></a>
        </p>
    </div>
</div>
<t:footer/>
