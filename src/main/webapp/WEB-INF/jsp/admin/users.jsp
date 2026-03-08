<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<fmt:message key="admin.manageUsers" var="pageTitle"/>
<t:header title="${pageTitle}"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <h1 style="margin-bottom:24px;"><fmt:message key="admin.users"/></h1>
        <form method="get" action="${pageContext.request.contextPath}/admin/users" style="margin-bottom:20px;display:flex;gap:8px;">
            <input type="text" name="q" class="form-input" placeholder="<fmt:message key="admin.searchUsername"/>" value="<c:out value="${search}"/>" style="max-width:300px;">
            <button type="submit" class="btn btn-primary"><fmt:message key="admin.search"/></button>
        </form>
        <div class="glass-card">
            <table style="width:100%;border-collapse:collapse;">
                <thead><tr style="text-align:left;border-bottom:1px solid var(--glass-border);"><th style="padding:12px 0;"><fmt:message key="admin.user"/></th><th><fmt:message key="admin.email"/></th><th><fmt:message key="admin.role"/></th><th><fmt:message key="admin.status"/></th><th><fmt:message key="admin.actions"/></th></tr></thead>
                <tbody>
                    <c:forEach items="${users}" var="u">
                        <tr style="border-bottom:1px solid var(--glass-border);">
                            <td style="padding:12px 0;">
                                <div class="avatar" style="display:inline-flex;vertical-align:middle;margin-right:8px;"><c:out value="${u.username != null && u.username.length() > 0 ? u.username.substring(0,1).toUpperCase() : '?'}"/></div>
                                <c:out value="${u.username}"/>
                            </td>
                            <td><c:out value="${u.email}"/></td>
                            <td><span class="module-badge"><c:out value="${u.role.name}"/></span></td>
                            <td><c:choose><c:when test="${u.active}"><fmt:message key="admin.active"/></c:when><c:otherwise><fmt:message key="admin.inactive"/></c:otherwise></c:choose></td>
                            <td>
                                <form method="post" action="${pageContext.request.contextPath}/admin/users" style="display:inline;">
                                    <input type="hidden" name="action" value="toggle">
                                    <input type="hidden" name="id" value="${u.id}">
                                    <input type="hidden" name="q" value="${search}">
                                    <button type="submit" class="btn btn-ghost" style="padding:4px 8px;font-size:0.8rem;"><fmt:message key="admin.toggle"/></button>
                                </form>
                                <a href="${pageContext.request.contextPath}/admin/users/edit?id=${u.id}" class="btn btn-ghost" style="padding:4px 8px;font-size:0.8rem;"><fmt:message key="admin.edit"/></a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
        <c:if test="${totalPages > 1}">
            <div style="display:flex;gap:8px;margin-top:16px;">
                <c:if test="${currentPage > 1}">
                    <a href="${pageContext.request.contextPath}/admin/users?page=${currentPage - 1}<c:if test="${not empty search}">&q=${search}</c:if>" class="btn btn-ghost"><fmt:message key="pagination.previous"/></a>
                </c:if>
                <span style="align-self:center;color:var(--text-secondary);"><fmt:message key="pagination.page"/> ${currentPage} <fmt:message key="common.of"/> ${totalPages}</span>
                <c:if test="${currentPage < totalPages}">
                    <a href="${pageContext.request.contextPath}/admin/users?page=${currentPage + 1}<c:if test="${not empty search}">&q=${search}</c:if>" class="btn btn-ghost"><fmt:message key="pagination.next"/></a>
                </c:if>
            </div>
        </c:if>
    </main>
</div>
<t:footer/>
