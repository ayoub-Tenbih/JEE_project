<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="Home"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <div style="margin-bottom:32px;">
            <h1 style="font-size:1.75rem;margin-bottom:8px;">Welcome, <c:out value="${currentUser.username}"/>!</h1>
            <p style="color:var(--text-secondary);">Browse modules and join the discussion.</p>
        </div>
        <div class="animate-stagger" style="display:grid;grid-template-columns:repeat(4,1fr);gap:20px;margin-bottom:32px;">
            <div class="glass-card stat-card">
                <div class="stat-number"><c:out value="${totalTopics}"/></div>
                <div class="stat-label">Topics</div>
            </div>
            <div class="glass-card stat-card">
                <div class="stat-number"><c:out value="${totalModules}"/></div>
                <div class="stat-label">Modules</div>
            </div>
            <div class="glass-card stat-card">
                <div class="stat-number"><c:out value="${totalMessages}"/></div>
                <div class="stat-label">Messages</div>
            </div>
            <div class="glass-card stat-card">
                <div class="stat-number"><c:out value="${totalUsers}"/></div>
                <div class="stat-label">Members</div>
            </div>
        </div>
        <c:if test="${not empty successMessage}">
            <div style="background:rgba(16,185,129,0.15);border:1px solid rgba(16,185,129,0.3);color:var(--success);padding:12px;border-radius:10px;margin-bottom:20px;"><c:out value="${successMessage}"/></div>
            <c:remove var="successMessage" scope="session"/>
        </c:if>
        <div style="display:grid;grid-template-columns:1fr 320px;gap:32px;">
            <div>
                <h2 style="margin-bottom:20px;font-size:1.25rem;">Modules</h2>
                <div style="display:grid;grid-template-columns:repeat(auto-fill,minmax(260px,1fr));gap:16px;">
                    <c:forEach items="${modules}" var="mod">
                        <a href="${pageContext.request.contextPath}/forum/module?id=${mod.id}" class="glass-card module-card" style="text-decoration:none;color:inherit;--module-color:${mod.color};">
                            <div class="module-icon">${mod.icon}</div>
                            <h3 style="margin-bottom:8px;font-size:1.1rem;"><c:out value="${mod.name}"/></h3>
                            <p style="color:var(--text-secondary);font-size:0.875rem;margin-bottom:12px;"><c:out value="${mod.description}"/></p>
                            <span class="module-badge"><c:out value="${mod.topicCount}"/> topics</span>
                        </a>
                    </c:forEach>
                </div>
            </div>
            <aside>
                <h2 style="margin-bottom:16px;font-size:1.1rem;">Recent topics</h2>
                <div>
                    <c:forEach items="${recentTopics}" var="t">
                        <a href="${pageContext.request.contextPath}/forum/topic?id=${t.id}" class="glass-card topic-item" style="text-decoration:none;color:inherit;display:block;margin-bottom:8px;">
                            <div style="flex:1;">
                                <div style="font-weight:600;margin-bottom:4px;"><c:out value="${t.title}"/></div>
                                <div style="font-size:0.8rem;color:var(--text-muted);"><c:out value="${t.authorUsername}"/> · ${t.messageCount} replies</div>
                            </div>
                            <c:if test="${t.solved}"><span class="solved-badge">Solved</span></c:if>
                        </a>
                    </c:forEach>
                    <c:if test="${empty recentTopics}"><p style="color:var(--text-muted);font-size:0.9rem;">No topics yet.</p></c:if>
                </div>
            </aside>
        </div>
    </main>
</div>
<t:footer/>
