<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="Manage Modules"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <h1 style="margin-bottom:24px;">Modules</h1>
        <c:if test="${not empty successMessage}">
            <div style="background:rgba(16,185,129,0.15);color:var(--success);padding:12px;border-radius:10px;margin-bottom:20px;"><c:out value="${successMessage}"/></div>
            <c:remove var="successMessage" scope="session"/>
        </c:if>
        <button type="button" class="btn btn-primary" style="margin-bottom:20px;" onclick="document.getElementById('new-module-modal').style.display='flex'">New Module</button>
        <div class="glass-card">
            <table style="width:100%;border-collapse:collapse;">
                <thead><tr style="text-align:left;border-bottom:1px solid var(--glass-border);"><th style="padding:12px 0;">Module</th><th>Description</th><th>Topics</th><th>Actions</th></tr></thead>
                <tbody>
                    <c:forEach items="${modules}" var="m">
                        <tr style="border-bottom:1px solid var(--glass-border);">
                            <td style="padding:12px 0;">${m.icon} <c:out value="${m.name}"/></td>
                            <td><c:out value="${m.description}"/></td>
                            <td>${m.topicCount}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/admin/modules/edit?id=${m.id}" class="btn btn-ghost" style="padding:4px 8px;font-size:0.8rem;">Edit</a>
                                <form method="post" action="${pageContext.request.contextPath}/admin/modules/delete" style="display:inline;" onsubmit="return confirm('Delete this module and all its topics?');">
                                    <input type="hidden" name="id" value="${m.id}">
                                    <button type="submit" class="btn btn-ghost" style="padding:4px 8px;font-size:0.8rem;color:var(--danger);">Delete</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
        <div id="new-module-modal" style="display:none;position:fixed;inset:0;background:rgba(0,0,0,0.6);align-items:center;justify-content:center;z-index:2000;" class="modal-overlay">
            <div class="glass-card" style="max-width:440px;width:100%;">
                <h2 style="margin-bottom:20px;">New Module</h2>
                <form method="post" action="${pageContext.request.contextPath}/admin/modules">
                    <div class="form-group">
                        <label class="form-label" for="name">Name</label>
                        <input type="text" id="name" name="name" class="form-input" required>
                    </div>
                    <div class="form-group">
                        <label class="form-label" for="description">Description</label>
                        <textarea id="description" name="description" class="form-textarea" rows="3"></textarea>
                    </div>
                    <div class="form-group">
                        <label class="form-label" for="icon">Icon (emoji)</label>
                        <input type="text" id="icon" name="icon" class="form-input" placeholder="📁" value="📁">
                    </div>
                    <div class="form-group">
                        <label class="form-label" for="color">Color</label>
                        <input type="text" id="color" name="color" class="form-input" placeholder="#6366f1" value="#6366f1">
                    </div>
                    <button type="submit" class="btn btn-primary">Create</button>
                    <button type="button" class="btn btn-ghost" onclick="document.getElementById('new-module-modal').style.display='none'">Cancel</button>
                </form>
            </div>
        </div>
        <script>
        (function(){
          var modal = document.getElementById('new-module-modal');
          if(modal) {
            modal.style.display = 'none';
            modal.addEventListener('click', function(e){ if(e.target === modal) modal.style.display = 'none'; });
          }
        })();
        </script>
    </main>
</div>
<t:footer/>
