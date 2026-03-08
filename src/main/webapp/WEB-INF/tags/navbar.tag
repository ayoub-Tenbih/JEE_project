<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<nav class="navbar">
    <a href="${pageContext.request.contextPath}/forum/home" class="navbar-brand"><i class="fas fa-graduation-cap"></i> <fmt:message key="app.name"/></a>
    <div style="display:flex;align-items:center;gap:12px;">
        <%-- Language switcher (compatible sans API URL) --%>
        <div class="lang-switcher" style="display:flex;align-items:center;gap:4px;">
            <i class="fas fa-globe" style="color:var(--text-muted);font-size:1rem;" title="<fmt:message key="lang.label"/>"></i>
            <a href="javascript:void(0)" class="btn btn-ghost lang-link ${sessionScope['jakarta.servlet.jsp.jstl.fmt.locale'] != null && sessionScope['jakarta.servlet.jsp.jstl.fmt.locale'].language == 'fr' ? 'active' : ''}" style="padding:6px 10px;font-size:0.85rem;" data-lang="fr" title="<fmt:message key="lang.fr"/>">FR</a>
            <span style="color:var(--text-muted);">|</span>
            <a href="javascript:void(0)" class="btn btn-ghost lang-link ${sessionScope['jakarta.servlet.jsp.jstl.fmt.locale'] != null && sessionScope['jakarta.servlet.jsp.jstl.fmt.locale'].language == 'en' ? 'active' : ''}" style="padding:6px 10px;font-size:0.85rem;" data-lang="en" title="<fmt:message key="lang.en"/>">EN</a>
        </div>
        <c:if test="${not empty currentUser}">
            <a href="${pageContext.request.contextPath}/forum/home" class="btn btn-ghost"><i class="fas fa-home"></i> <fmt:message key="nav.home"/></a>
            <div class="notif-bell">
                <a href="${pageContext.request.contextPath}/forum/home" style="color:inherit;text-decoration:none;font-size:1.1rem;" title="<fmt:message key="nav.notifications"/>"><i class="fas fa-bell"></i></a>
                <span id="notif-count" class="notif-count" style="display:none;">0</span>
            </div>
            <div style="position:relative;display:inline-block;">
                <button class="btn btn-ghost" style="display:flex;align-items:center;gap:8px;" onclick="var d=document.getElementById('user-dropdown'); d.style.display=d.style.display==='none'?'block':'none';">
                    <div class="avatar"><c:out value="${currentUser.username != null && currentUser.username.length() > 0 ? currentUser.username.substring(0,1).toUpperCase() : '?'}"/></div>
                    <c:out value="${currentUser.username}"/>
                    <i class="fas fa-chevron-down" style="font-size:0.7rem;"></i>
                </button>
                <div id="user-dropdown" style="display:none;position:absolute;top:100%;right:0;margin-top:4px;background:var(--bg-panel);border:1px solid var(--border);border-radius:10px;padding:8px;min-width:160px;z-index:100;box-shadow:var(--shadow-md);">
                    <a href="${pageContext.request.contextPath}/profile?id=${currentUser.id}" class="sidebar-item" style="display:block;margin-bottom:4px;"><i class="fas fa-user"></i> <fmt:message key="nav.profile"/></a>
                    <c:if test="${currentUser.admin or currentUser.role.name == 'ADMIN'}">
                        <a href="${pageContext.request.contextPath}/admin/dashboard" class="sidebar-item" style="display:block;margin-bottom:4px;"><i class="fas fa-cog"></i> <fmt:message key="nav.admin"/></a>
                    </c:if>
                    <a href="${pageContext.request.contextPath}/auth/logout" class="sidebar-item" style="display:block;"><i class="fas fa-sign-out-alt"></i> <fmt:message key="nav.logout"/></a>
                </div>
            </div>
        </c:if>
        <c:if test="${empty currentUser}">
            <a href="${pageContext.request.contextPath}/auth/login" class="btn btn-ghost"><i class="fas fa-sign-in-alt"></i> <fmt:message key="nav.login"/></a>
            <a href="${pageContext.request.contextPath}/auth/register" class="btn btn-primary"><i class="fas fa-user-plus"></i> <fmt:message key="nav.register"/></a>
        </c:if>
    </div>
</nav>
<script>
(function(){
  function switchLang(lang) {
    var href = window.location.href;
    var hrefNoHash = href.indexOf('#') >= 0 ? href.substring(0, href.indexOf('#')) : href;
    var q = hrefNoHash.indexOf('?');
    var base = q >= 0 ? hrefNoHash.substring(0, q) : hrefNoHash;
    var search = q >= 0 ? hrefNoHash.substring(q + 1) : '';
    var params = [];
    if (search.length > 0) {
      var pairs = search.split('&');
      for (var i = 0; i < pairs.length; i++) {
        if (pairs[i].indexOf('lang=') !== 0) params.push(pairs[i]);
      }
    }
    params.push('lang=' + encodeURIComponent(lang));
    var newUrl = base + '?' + params.join('&');
    if (typeof console !== 'undefined' && console.debug) console.debug('[EduForum i18n] switchLang:', lang, '->', newUrl);
    window.location.href = newUrl;
  }
  var langLinks = document.querySelectorAll('.lang-switcher a[data-lang]');
  for (var i = 0; i < langLinks.length; i++) {
    langLinks[i].onclick = function(e) { e.preventDefault(); switchLang(this.getAttribute('data-lang')); return false; };
  }
})();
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
