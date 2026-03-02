<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="Admin Dashboard"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <h1 style="margin-bottom:24px;">Admin Dashboard</h1>
        <div class="animate-stagger" style="display:grid;grid-template-columns:repeat(4,1fr);gap:20px;margin-bottom:32px;">
            <div class="glass-card stat-card">
                <div class="stat-number"><c:out value="${usersCount}"/></div>
                <div class="stat-label">Users</div>
            </div>
            <div class="glass-card stat-card">
                <div class="stat-number"><c:out value="${topicsCount}"/></div>
                <div class="stat-label">Topics</div>
            </div>
            <div class="glass-card stat-card">
                <div class="stat-number"><c:out value="${messagesCount}"/></div>
                <div class="stat-label">Messages</div>
            </div>
            <div class="glass-card stat-card">
                <div class="stat-number"><c:out value="${modulesCount}"/></div>
                <div class="stat-label">Modules</div>
            </div>
        </div>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:24px;">
            <div class="glass-card">
                <h2 style="margin-bottom:16px;font-size:1.1rem;">Recent users</h2>
                <table style="width:100%;border-collapse:collapse;">
                    <thead><tr style="text-align:left;border-bottom:1px solid var(--glass-border);"><th style="padding:8px 0;">User</th><th>Role</th><th>Status</th></tr></thead>
                    <tbody>
                        <c:forEach items="${recentUsers}" var="u">
                            <tr style="border-bottom:1px solid var(--glass-border);">
                                <td style="padding:8px 0;"><a href="${pageContext.request.contextPath}/profile?id=${u.id}" style="color:inherit;"><c:out value="${u.username}"/></a></td>
                                <td><span class="module-badge"><c:out value="${u.role.name}"/></span></td>
                                <td><c:out value="${u.active ? 'Active' : 'Inactive'}"/></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-ghost" style="margin-top:12px;">View all users</a>
            </div>
            <div class="glass-card">
                <h2 style="margin-bottom:16px;font-size:1.1rem;">Recent topics</h2>
                <table style="width:100%;border-collapse:collapse;">
                    <thead><tr style="text-align:left;border-bottom:1px solid var(--glass-border);"><th style="padding:8px 0;">Topic</th><th>Module</th></tr></thead>
                    <tbody>
                        <c:forEach items="${recentTopics}" var="t">
                            <tr style="border-bottom:1px solid var(--glass-border);">
                                <td style="padding:8px 0;"><a href="${pageContext.request.contextPath}/forum/topic?id=${t.id}" style="color:inherit;"><c:out value="${t.title}"/></a></td>
                                <td><c:out value="${t.moduleName}"/></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <a href="${pageContext.request.contextPath}/admin/topics" class="btn btn-ghost" style="margin-top:12px;">View all topics</a>
            </div>
        </div>
        <div style="margin-top:24px;">
            <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-primary">Manage users</a>
            <a href="${pageContext.request.contextPath}/admin/modules" class="btn btn-primary" style="margin-left:8px;">Manage modules</a>
        </div>
    </main>
</div>
<t:footer/>
