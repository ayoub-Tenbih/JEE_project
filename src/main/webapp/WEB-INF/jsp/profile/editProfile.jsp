<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<fmt:message key="profile.edit" var="pageTitle"/>
<t:header title="${pageTitle}"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <div class="glass-card" style="max-width:480px;">
            <h1 style="margin-bottom:24px;"><fmt:message key="profile.edit"/></h1>
            <c:if test="${not empty successMessage}">
                <div style="background:rgba(16,185,129,0.15);border:1px solid rgba(16,185,129,0.3);color:var(--success);padding:12px;border-radius:10px;margin-bottom:20px;"><c:out value="${successMessage}"/></div>
                <c:remove var="successMessage" scope="session"/>
            </c:if>
            <c:if test="${not empty errorMessage}">
                <div style="background:rgba(239,68,68,0.15);border:1px solid rgba(239,68,68,0.3);color:var(--danger);padding:12px;border-radius:10px;margin-bottom:20px;"><c:out value="${errorMessage}"/></div>
                <c:remove var="errorMessage" scope="session"/>
            </c:if>
            <form method="post" action="${pageContext.request.contextPath}/profile/edit">
                <div class="form-group">
                    <label class="form-label" for="bio"><fmt:message key="profile.bio"/></label>
                    <textarea id="bio" name="bio" class="form-textarea" rows="4" placeholder="<fmt:message key="profile.bioPlaceholder"/>"><c:out value="${user.bio}"/></textarea>
                </div>
                <div class="form-group">
                    <label class="form-label" for="avatarUrl"><fmt:message key="profile.avatarUrl"/></label>
                    <input type="url" id="avatarUrl" name="avatarUrl" class="form-input" placeholder="https://..." value="<c:out value="${user.avatarUrl}"/>">
                </div>
                <button type="submit" class="btn btn-primary"><fmt:message key="profile.save"/></button>
                <a href="${pageContext.request.contextPath}/profile?id=${user.id}" class="btn btn-ghost" style="margin-left:8px;"><fmt:message key="profile.cancel"/></a>
            </form>
            <hr style="border:none;border-top:1px solid var(--glass-border);margin:24px 0;">
            <h3 style="margin-bottom:12px;"><fmt:message key="profile.changePassword"/></h3>
            <form method="post" action="${pageContext.request.contextPath}/profile/password">
                <div class="form-group">
                    <label class="form-label" for="oldPassword"><fmt:message key="profile.currentPassword"/></label>
                    <input type="password" id="oldPassword" name="oldPassword" class="form-input" required>
                </div>
                <div class="form-group">
                    <label class="form-label" for="newPassword"><fmt:message key="profile.newPassword"/></label>
                    <input type="password" id="newPassword" name="newPassword" class="form-input" required minlength="8">
                </div>
                <div class="form-group">
                    <label class="form-label" for="confirmPassword"><fmt:message key="profile.confirmNewPassword"/></label>
                    <input type="password" id="confirmPassword" name="confirmPassword" class="form-input" required minlength="8">
                </div>
                <button type="submit" class="btn btn-ghost"><fmt:message key="profile.changePassword"/></button>
            </form>
        </div>
    </main>
</div>
<t:footer/>
