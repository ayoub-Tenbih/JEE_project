<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="${profileUser.username}"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <div class="glass-card" style="margin-bottom:24px;display:flex;align-items:flex-start;gap:24px;">
            <div class="avatar avatar-lg"><c:out value="${profileUser.username != null && profileUser.username.length() > 0 ? profileUser.username.substring(0,1).toUpperCase() : '?'}"/></div>
            <div style="flex:1;">
                <h1 style="font-size:1.5rem;margin-bottom:8px;"><c:out value="${profileUser.username}"/></h1>
                <c:if test="${not empty profileUser.bio}"><p style="color:var(--text-secondary);margin-bottom:12px;"><c:out value="${profileUser.bio}"/></p></c:if>
                <div style="font-size:0.85rem;color:var(--text-muted);"><fmt:message key="profile.joined"/> <c:out value="${profileUser.createdAt}"/></div>
                <div style="display:flex;gap:24px;margin-top:16px;">
                    <span><strong>${topicCount}</strong> <fmt:message key="profile.topicsCount"/></span>
                    <span><strong>${messageCount}</strong> <fmt:message key="profile.messagesCount"/></span>
                    <span><strong>${acceptedCount}</strong> <fmt:message key="profile.acceptedCount"/></span>
                </div>
                <c:if test="${currentUser.id == profileUser.id}">
                    <a href="${pageContext.request.contextPath}/profile/edit" class="btn btn-primary" style="margin-top:16px;"><fmt:message key="profile.edit"/></a>
                </c:if>
            </div>
        </div>
        <h2 style="margin-bottom:16px;font-size:1.1rem;"><fmt:message key="profile.recentTopics"/></h2>
        <c:forEach items="${userTopics}" var="t">
            <a href="${pageContext.request.contextPath}/forum/topic?id=${t.id}" class="glass-card topic-item" style="text-decoration:none;color:inherit;display:block;margin-bottom:8px;">
                <div style="font-weight:600;margin-bottom:4px;"><c:out value="${t.title}"/></div>
                <div style="font-size:0.8rem;color:var(--text-muted);"><c:out value="${t.moduleName}"/> · ${t.messageCount} <fmt:message key="topic.replies"/></div>
            </a>
        </c:forEach>
        <c:if test="${empty userTopics}"><p style="color:var(--text-muted);"><fmt:message key="profile.noTopicsYet"/></p></c:if>
    </main>
</div>
<t:footer/>
