<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="${module.name}"/>
<t:navbar/>
<div class="conversation-layout">
    <aside class="sidebar-modules">
        <div class="sidebar-section-title"><fmt:message key="sidebar.sectionModules"/></div>
        <c:forEach items="${modules}" var="moduleItem">
            <a href="${pageContext.request.contextPath}/forum/module?id=${moduleItem.id}" class="sidebar-item ${module.id == moduleItem.id ? 'active' : ''}">
                <i class="fas fa-folder"></i>
                <span><c:out value="${moduleItem.name}"/></span>
                <span class="count">${moduleItem.topicCount}</span>
            </a>
        </c:forEach>
        <div class="sidebar-section-title"><fmt:message key="sidebar.sectionNav"/></div>
        <a href="${pageContext.request.contextPath}/forum/home" class="sidebar-item"><i class="fas fa-home"></i> <fmt:message key="sidebar.home"/></a>
        <c:if test="${not empty currentUser}">
            <a href="${pageContext.request.contextPath}/profile?id=${currentUser.id}" class="sidebar-item"><i class="fas fa-user"></i> <fmt:message key="sidebar.myProfile"/></a>
        </c:if>
    </aside>
    <div class="conversation-list-panel">
        <div class="conversation-list-header">
            <h2><i class="fas fa-comments"></i> <c:out value="${module.name}"/></h2>
            <p style="font-size:0.85rem;color:var(--text-muted);margin-bottom:12px;"><c:out value="${module.description}"/></p>
            <a href="${pageContext.request.contextPath}/forum/topic/new?moduleId=${module.id}" class="btn btn-primary" style="width:100%;"><i class="fas fa-plus"></i> <fmt:message key="module.newTopic"/></a>
        </div>
        <div class="conversation-list-section-title"><fmt:message key="module.subjects"/> <span style="color:var(--text-muted);font-weight:400;">(${totalTopics})</span></div>
        <div class="conversation-list">
            <c:forEach items="${topics}" var="t">
                <a href="${pageContext.request.contextPath}/forum/topic?id=${t.id}" class="conversation-item">
                    <div class="avatar"><c:out value="${t.authorUsername != null && t.authorUsername.length() > 0 ? t.authorUsername.substring(0,1).toUpperCase() : '?'}"/></div>
                    <div class="conv-body">
                        <div class="conv-title"><c:out value="${t.title}"/></div>
                        <div class="conv-preview"><c:out value="${t.authorUsername}"/> · ${t.messageCount} <fmt:message key="topic.repliesCount"/></div>
                    </div>
                    <div class="conv-meta">
                        <div class="conv-time">${t.createdAt}</div>
                        <c:if test="${t.solved}"><span class="solved-badge"><fmt:message key="topic.solved"/></span></c:if>
                    </div>
                </a>
            </c:forEach>
        </div>
        <c:if test="${empty topics}">
            <p style="padding:20px;color:var(--text-muted);font-size:0.9rem;"><fmt:message key="module.noTopicsInModule"/></p>
        </c:if>
        <c:if test="${totalPages > 1}">
            <div style="padding:16px;border-top:1px solid var(--border);display:flex;gap:8px;align-items:center;justify-content:center;">
                <c:if test="${currentPage > 1}">
                    <a href="${pageContext.request.contextPath}/forum/module?id=${module.id}&page=${currentPage - 1}" class="btn btn-ghost" style="padding:6px 12px;"><i class="fas fa-chevron-left"></i></a>
                </c:if>
                <span style="font-size:0.85rem;color:var(--text-muted);"><fmt:message key="pagination.page"/> ${currentPage} / ${totalPages}</span>
                <c:if test="${currentPage < totalPages}">
                    <a href="${pageContext.request.contextPath}/forum/module?id=${module.id}&page=${currentPage + 1}" class="btn btn-ghost" style="padding:6px 12px;"><i class="fas fa-chevron-right"></i></a>
                </c:if>
            </div>
        </c:if>
    </div>
    <div class="conversation-panel" style="align-items:center;justify-content:center;background:var(--bg-body);">
        <div style="text-align:center;padding:40px;">
            <i class="fas fa-comment-dots" style="font-size:4rem;color:var(--text-muted);margin-bottom:16px;"></i>
            <h3 style="font-size:1.1rem;margin-bottom:8px;color:var(--text-primary);"><fmt:message key="module.selectTopic"/></h3>
            <p style="color:var(--text-muted);font-size:0.9rem;"><fmt:message key="module.selectTopicHint"/></p>
        </div>
    </div>
</div>
<t:footer/>
