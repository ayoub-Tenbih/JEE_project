<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<nav class="navbar">
    <a href="${pageContext.request.contextPath}/forum/home" class="navbar-brand">🎓 EduForum</a>
    <div style="display:flex;align-items:center;gap:16px;">
        <c:if test="${not empty currentUser}">
            <a href="${pageContext.request.contextPath}/forum/home" class="btn btn-ghost">Home</a>
            <div class="notif-bell">
                <a href="${pageContext.request.contextPath}/forum/home" style="color:inherit;text-decoration:none;font-size:1.2rem;" title="Notifications">🔔</a>
                <span id="notif-count" class="notif-count" style="display:none;">0</span>
            </div>
            <div style="position:relative;display:inline-block;">
                <button class="btn btn-ghost" style="display:flex;align-items:center;gap:8px;" onclick="document.getElementById('user-dropdown').classList.toggle('show')">
                    <div class="avatar"><c:out value="${currentUser.username != null && currentUser.username.length() > 0 ? currentUser.username.substring(0,1).toUpperCase() : '?'}"/></div>
                    <c:out value="${currentUser.username}"/>
                    <span style="font-size:0.7rem;">▼</span>
                </button>
                <div id="user-dropdown" style="display:none;position:absolute;top:100%;right:0;margin-top:4px;background:var(--bg-card);border:1px solid var(--glass-border);border-radius:10px;padding:8px;min-width:160px;z-index:100;">
                    <a href="${pageContext.request.contextPath}/profile?id=${currentUser.id}" class="sidebar-item" style="display:block;margin-bottom:4px;">Profile</a>
                    <c:if test="${currentUser.admin or currentUser.role.name == 'ADMIN'}">
                        <a href="${pageContext.request.contextPath}/admin/dashboard" class="sidebar-item" style="display:block;margin-bottom:4px;">Admin</a>
                    </c:if>
                    <a href="${pageContext.request.contextPath}/auth/logout" class="sidebar-item" style="display:block;">Logout</a>
                </div>
            </div>
        </c:if>
        <c:if test="${empty currentUser}">
            <a href="${pageContext.request.contextPath}/auth/login" class="btn btn-ghost">Login</a>
            <a href="${pageContext.request.contextPath}/auth/register" class="btn btn-primary">Register</a>
        </c:if>
    </div>
</nav>
<script>
(function(){ var uid = '<c:out value="${currentUser != null ? currentUser.id : 0}"/>';
 if(uid !== '0') {
   setInterval(async function(){
     try {
       const res = await fetch('${pageContext.request.contextPath}/api/notifications/count');
       if(res.ok) {
         const data = await res.json();
         const badge = document.getElementById('notif-count');
         if(badge) { badge.textContent = data.count; badge.style.display = data.count > 0 ? 'flex' : 'none'; }
       }
     } catch(e) {}
   }, 30000);
 }
})();
</script>
