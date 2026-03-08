<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<fmt:message key="nav.home" var="pageTitle"/>
<t:header title="${pageTitle}"/>
<t:navbar/>
<div class="conversation-layout">
    <aside class="sidebar-modules">
        <div class="sidebar-section-title"><fmt:message key="sidebar.sectionModules"/></div>
        <c:forEach items="${modules}" var="moduleItem">
            <a href="${pageContext.request.contextPath}/forum/module?id=${moduleItem.id}" class="sidebar-item">
                <i class="fas fa-folder"></i>
                <span><c:out value="${moduleItem.name}"/></span>
                <span class="count">${moduleItem.topicCount}</span>
            </a>
        </c:forEach>
        <div class="sidebar-section-title"><fmt:message key="sidebar.sectionNav"/></div>
        <a href="${pageContext.request.contextPath}/forum/home" class="sidebar-item active"><i class="fas fa-home"></i> <fmt:message key="sidebar.home"/></a>
        <c:if test="${not empty currentUser}">
            <a href="${pageContext.request.contextPath}/profile?id=${currentUser.id}" class="sidebar-item"><i class="fas fa-user"></i> <fmt:message key="sidebar.myProfile"/></a>
        </c:if>
    </aside>
    <div class="conversation-list-panel">
        <div class="conversation-list-header">
            <h2><i class="fas fa-comments"></i> <fmt:message key="home.recentConversations"/></h2>
            <div class="search-box" style="margin-top:8px;">
                <i class="fas fa-search"></i>
                <input type="text" placeholder="<fmt:message key="home.searchPlaceholder"/>" readonly style="cursor:pointer;">
            </div>
        </div>
        <div class="conversation-list-section-title"><fmt:message key="home.recentTopicsTitle"/></div>
        <div class="conversation-list">
            <c:forEach items="${recentTopics}" var="t">
                <a href="${pageContext.request.contextPath}/forum/topic?id=${t.id}" class="conversation-item">
                    <div class="avatar"><c:out value="${t.authorUsername != null && t.authorUsername.length() > 0 ? t.authorUsername.substring(0,1).toUpperCase() : '?'}"/></div>
                    <div class="conv-body">
                        <div class="conv-title"><c:out value="${t.title}"/></div>
                        <div class="conv-preview"><c:out value="${t.moduleName}"/> · <c:out value="${t.authorUsername}"/> · ${t.messageCount} <fmt:message key="topic.repliesCount"/></div>
                    </div>
                    <div class="conv-meta">
                        <div class="conv-time">${t.createdAt}</div>
                        <c:if test="${t.solved}"><span class="solved-badge"><fmt:message key="topic.solved"/></span></c:if>
                    </div>
                </a>
            </c:forEach>
        </div>
        <c:if test="${empty recentTopics}"><p style="padding:20px;color:var(--text-muted);font-size:0.9rem;"><fmt:message key="home.noRecentTopics"/></p></c:if>
    </div>
    <div class="conversation-panel" style="overflow-y:auto;">
        <div style="padding:24px;">
            <h1 style="font-size:1.5rem;margin-bottom:8px;"><fmt:message key="home.welcomeUser"><fmt:param value="${currentUser.username}"/></fmt:message></h1>
            <p style="color:var(--text-muted);margin-bottom:24px;"><fmt:message key="home.browse"/></p>
            <c:if test="${not empty successMessage}">
                <div style="background:#d1fae5;border:1px solid #a7f3d0;color:var(--success);padding:12px;border-radius:10px;margin-bottom:20px;"><c:out value="${successMessage}"/></div>
                <c:remove var="successMessage" scope="session"/>
            </c:if>
            <div style="display:grid;grid-template-columns:repeat(2,1fr);gap:16px;margin-bottom:24px;">
                <div class="stat-card">
                    <div class="stat-number"><c:out value="${totalTopics}"/></div>
                    <div class="stat-label"><fmt:message key="home.statTopics"/></div>
                </div>
                <div class="stat-card">
                    <div class="stat-number"><c:out value="${totalModules}"/></div>
                    <div class="stat-label"><fmt:message key="home.statModules"/></div>
                </div>
                <div class="stat-card">
                    <div class="stat-number"><c:out value="${totalMessages}"/></div>
                    <div class="stat-label"><fmt:message key="home.statMessages"/></div>
                </div>
                <div class="stat-card">
                    <div class="stat-number"><c:out value="${totalUsers}"/></div>
                    <div class="stat-label"><fmt:message key="home.statMembers"/></div>
                </div>
            </div>
            <p style="font-size:0.9rem;color:var(--text-muted);"><fmt:message key="home.statsHint"/></p>
        </div>
    </div>
</div>
<t:footer/>
