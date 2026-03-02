<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="Edit User"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <div class="glass-card" style="max-width:480px;">
            <h1 style="margin-bottom:24px;">Edit user</h1>
            <form method="post" action="${pageContext.request.contextPath}/admin/users/edit">
                <input type="hidden" name="id" value="${editUser.id}">
                <div class="form-group">
                    <label class="form-label">Username</label>
                    <input type="text" class="form-input" value="<c:out value="${editUser.username}"/>" disabled>
                </div>
                <div class="form-group">
                    <label class="form-label">Email</label>
                    <input type="email" class="form-input" value="<c:out value="${editUser.email}"/>" disabled>
                </div>
                <div class="form-group">
                    <label class="form-label" for="role">Role</label>
                    <select id="role" name="role" class="form-select">
                        <option value="STUDENT" <c:if test="${editUser.role.name == 'STUDENT'}">selected</c:if>>STUDENT</option>
                        <option value="ADMIN" <c:if test="${editUser.role.name == 'ADMIN'}">selected</c:if>>ADMIN</option>
                    </select>
                </div>
                <div class="form-group">
                    <input type="hidden" name="isActive" value="false">
                    <label style="display:flex;align-items:center;gap:8px;cursor:pointer;">
                        <input type="checkbox" name="isActive" value="true" <c:if test="${editUser.active}">checked</c:if>>
                        <span class="form-label" style="margin:0;">Active</span>
                    </label>
                </div>
                <button type="submit" class="btn btn-primary">Save</button>
                <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-ghost" style="margin-left:8px;">Cancel</a>
            </form>
        </div>
    </main>
</div>
<t:footer/>
