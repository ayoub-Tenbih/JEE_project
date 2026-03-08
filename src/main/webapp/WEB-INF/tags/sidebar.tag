<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<aside class="sidebar">
    <a href="${pageContext.request.contextPath}/forum/home" class="sidebar-item ${param.active == 'home' ? 'active' : ''}"><i class="fas fa-home"></i> <fmt:message key="sidebar.home"/></a>
    <c:if test="${not empty modules}">
        <div style="color:var(--text-muted);font-size:0.75rem;padding:10px 14px;margin-bottom:4px;"><fmt:message key="nav.modules"/></div>
        <c:forEach items="${modules}" var="moduleItem">
            <a href="${pageContext.request.contextPath}/forum/module?id=${moduleItem.id}" class="sidebar-item"><i class="fas fa-folder"></i> <c:out value="${moduleItem.name}"/></a>
        </c:forEach>
    </c:if>
    <div style="border-top:1px solid var(--border);margin:12px 0;"></div>
    <c:if test="${not empty currentUser}">
        <a href="${pageContext.request.contextPath}/profile?id=${currentUser.id}" class="sidebar-item ${param.active == 'profile' ? 'active' : ''}"><i class="fas fa-user"></i> <fmt:message key="sidebar.myProfile"/></a>
    </c:if>
    <c:if test="${not empty currentUser && (currentUser.admin or currentUser.role.name == 'ADMIN')}">
        <a href="${pageContext.request.contextPath}/admin/dashboard" class="sidebar-item"><i class="fas fa-cog"></i> <fmt:message key="nav.admin"/></a>
    </c:if>
</aside>
