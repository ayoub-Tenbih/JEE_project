<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<aside class="sidebar">
    <a href="${pageContext.request.contextPath}/forum/home" class="sidebar-item ${param.active == 'home' ? 'active' : ''}">🏠 Home</a>
    <c:if test="${not empty modules}">
        <div style="color:var(--text-muted);font-size:0.75rem;padding:10px 14px;margin-bottom:4px;">MODULES</div>
        <c:forEach items="${modules}" var="mod">
            <a href="${pageContext.request.contextPath}/forum/module?id=${mod.id}" class="sidebar-item">${mod.icon} <c:out value="${mod.name}"/></a>
        </c:forEach>
    </c:if>
    <div style="border-top:1px solid var(--glass-border);margin:12px 0;"></div>
    <c:if test="${not empty currentUser}">
        <a href="${pageContext.request.contextPath}/profile?id=${currentUser.id}" class="sidebar-item ${param.active == 'profile' ? 'active' : ''}">👤 My Profile</a>
    </c:if>
    <c:if test="${not empty currentUser && (currentUser.admin or currentUser.role.name == 'ADMIN')}">
        <a href="${pageContext.request.contextPath}/admin/dashboard" class="sidebar-item">⚙️ Admin</a>
    </c:if>
</aside>
