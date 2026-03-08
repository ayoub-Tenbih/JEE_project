<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<fmt:message key="newtopic.title" var="pageTitle"/>
<t:header title="${pageTitle}"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <div class="glass-card" style="max-width:640px;">
            <h1 style="margin-bottom:24px;"><i class="fas fa-plus-circle"></i> <fmt:message key="newtopic.title"/></h1>
            <c:if test="${not empty errorMessage}">
                <div style="background:rgba(239,68,68,0.15);border:1px solid rgba(239,68,68,0.3);color:var(--danger);padding:12px;border-radius:10px;margin-bottom:20px;"><c:out value="${errorMessage}"/></div>
            </c:if>
            <form method="post" action="${pageContext.request.contextPath}/forum/topic/new">
                <div class="form-group">
                    <label class="form-label" for="moduleId"><fmt:message key="newtopic.module"/></label>
                    <select id="moduleId" name="moduleId" class="form-select" required>
                        <c:forEach items="${modules}" var="moduleItem">
                            <option value="${moduleItem.id}" <c:if test="${selectedModuleId == moduleItem.id}">selected</c:if>><c:out value="${moduleItem.name}"/></option>
                        </c:forEach>
                    </select>
                </div>
                <div class="form-group">
                    <label class="form-label" for="title"><fmt:message key="newtopic.titleLabel"/></label>
                    <input type="text" id="title" name="title" class="form-input" required placeholder="<fmt:message key="newtopic.titlePlaceholder"/>" value="<c:out value="${title}"/>">
                </div>
                <div class="form-group">
                    <label class="form-label" for="content"><fmt:message key="newtopic.contentLabel"/></label>
                    <textarea id="content" name="content" class="form-textarea" rows="8" required placeholder="<fmt:message key="newtopic.contentPlaceholder"/>"><c:out value="${content}"/></textarea>
                </div>
                <button type="submit" class="btn btn-primary"><fmt:message key="newtopic.create"/></button>
                <a href="${pageContext.request.contextPath}/forum/home" class="btn btn-ghost" style="margin-left:8px;"><fmt:message key="newtopic.cancel"/></a>
            </form>
        </div>
    </main>
</div>
<t:footer/>
