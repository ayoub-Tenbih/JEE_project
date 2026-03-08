<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<fmt:message key="admin.dashboard" var="pageTitle"/>
<t:header title="${pageTitle}"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <h1 style="margin-bottom:24px;"><fmt:message key="admin.dashboard"/></h1>
        <div class="animate-stagger" style="display:grid;grid-template-columns:repeat(4,1fr);gap:20px;margin-bottom:32px;">
            <div class="glass-card stat-card">
                <div class="stat-number"><c:out value="${usersCount}"/></div>
                <div class="stat-label"><fmt:message key="admin.users"/></div>
            </div>
            <div class="glass-card stat-card">
                <div class="stat-number"><c:out value="${topicsCount}"/></div>
                <div class="stat-label"><fmt:message key="home.topics"/></div>
            </div>
            <div class="glass-card stat-card">
                <div class="stat-number"><c:out value="${messagesCount}"/></div>
                <div class="stat-label"><fmt:message key="home.messages"/></div>
            </div>
            <div class="glass-card stat-card">
                <div class="stat-number"><c:out value="${modulesCount}"/></div>
                <div class="stat-label"><fmt:message key="home.modules"/></div>
            </div>
        </div>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:24px;">
            <div class="glass-card">
                <h2 style="margin-bottom:16px;font-size:1.1rem;"><fmt:message key="admin.recentUsers"/></h2>
                <table style="width:100%;border-collapse:collapse;">
                    <thead><tr style="text-align:left;border-bottom:1px solid var(--glass-border);"><th style="padding:8px 0;"><fmt:message key="admin.user"/></th><th><fmt:message key="admin.role"/></th><th><fmt:message key="admin.status"/></th></tr></thead>
                    <tbody>
                        <c:forEach items="${recentUsers}" var="u">
                            <tr style="border-bottom:1px solid var(--glass-border);">
                                <td style="padding:8px 0;"><a href="${pageContext.request.contextPath}/profile?id=${u.id}" style="color:inherit;"><c:out value="${u.username}"/></a></td>
                                <td><span class="module-badge"><c:out value="${u.role.name}"/></span></td>
                                <td><c:choose><c:when test="${u.active}"><fmt:message key="admin.active"/></c:when><c:otherwise><fmt:message key="admin.inactive"/></c:otherwise></c:choose></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-ghost" style="margin-top:12px;"><fmt:message key="admin.viewAllUsers"/></a>
            </div>
            <div class="glass-card">
                <h2 style="margin-bottom:16px;font-size:1.1rem;"><fmt:message key="admin.recentTopics"/></h2>
                <table style="width:100%;border-collapse:collapse;">
                    <thead><tr style="text-align:left;border-bottom:1px solid var(--glass-border);"><th style="padding:8px 0;"><fmt:message key="admin.topic"/></th><th><fmt:message key="nav.modules"/></th></tr></thead>
                    <tbody>
                        <c:forEach items="${recentTopics}" var="t">
                            <tr style="border-bottom:1px solid var(--glass-border);">
                                <td style="padding:8px 0;"><a href="${pageContext.request.contextPath}/forum/topic?id=${t.id}" style="color:inherit;"><c:out value="${t.title}"/></a></td>
                                <td><c:out value="${t.moduleName}"/></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <a href="${pageContext.request.contextPath}/admin/topics" class="btn btn-ghost" style="margin-top:12px;"><fmt:message key="admin.viewAllTopics"/></a>
            </div>
        </div>
        <div style="margin-top:24px;">
            <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-primary"><fmt:message key="admin.manageUsers"/></a>
            <a href="${pageContext.request.contextPath}/admin/modules" class="btn btn-primary" style="margin-left:8px;"><fmt:message key="admin.manageModules"/></a>
        </div>
    </main>
</div>
<t:footer/>
