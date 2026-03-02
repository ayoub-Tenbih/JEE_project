<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="${module.name}"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <div class="glass-card" style="margin-bottom:24px;--module-color:${module.color};">
            <div style="display:flex;align-items:flex-start;justify-content:space-between;flex-wrap:wrap;gap:16px;">
                <div>
                    <span class="module-icon">${module.icon}</span>
                    <h1 style="font-size:1.75rem;margin:8px 0;"><c:out value="${module.name}"/></h1>
                    <p style="color:var(--text-secondary);"><c:out value="${module.description}"/></p>
                    <span class="module-badge"><c:out value="${totalTopics}"/> topics</span>
                </div>
                <a href="${pageContext.request.contextPath}/forum/topic/new?moduleId=${module.id}" class="btn btn-primary">New Topic</a>
            </div>
        </div>
        <h2 style="margin-bottom:16px;font-size:1.1rem;">Topics</h2>
        <c:forEach items="${topics}" var="t">
            <a href="${pageContext.request.contextPath}/forum/topic?id=${t.id}" class="glass-card topic-item" style="text-decoration:none;color:inherit;display:flex;align-items:center;gap:16px;">
                <div style="flex:1;">
                    <div style="font-weight:600;margin-bottom:4px;"><c:out value="${t.title}"/></div>
                    <div style="font-size:0.8rem;color:var(--text-muted);"><c:out value="${t.authorUsername}"/> · <c:out value="${t.createdAt}"/> · ${t.messageCount} replies</div>
                </div>
                <c:if test="${t.solved}"><span class="solved-badge">Solved</span></c:if>
            </a>
        </c:forEach>
        <c:if test="${empty topics}"><p style="color:var(--text-muted);">No topics in this module yet.</p></c:if>
        <c:if test="${totalPages > 1}">
            <div style="display:flex;gap:8px;margin-top:24px;">
                <c:if test="${currentPage > 1}">
                    <a href="${pageContext.request.contextPath}/forum/module?id=${module.id}&page=${currentPage - 1}" class="btn btn-ghost">Previous</a>
                </c:if>
                <span style="align-self:center;color:var(--text-secondary);">Page ${currentPage} of ${totalPages}</span>
                <c:if test="${currentPage < totalPages}">
                    <a href="${pageContext.request.contextPath}/forum/module?id=${module.id}&page=${currentPage + 1}" class="btn btn-ghost">Next</a>
                </c:if>
            </div>
        </c:if>
    </main>
</div>
<t:footer/>
