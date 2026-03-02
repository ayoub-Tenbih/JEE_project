<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="New Topic"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <div class="glass-card" style="max-width:640px;">
            <h1 style="margin-bottom:24px;">New Topic</h1>
            <c:if test="${not empty errorMessage}">
                <div style="background:rgba(239,68,68,0.15);border:1px solid rgba(239,68,68,0.3);color:var(--danger);padding:12px;border-radius:10px;margin-bottom:20px;"><c:out value="${errorMessage}"/></div>
            </c:if>
            <form method="post" action="${pageContext.request.contextPath}/forum/topic/new">
                <div class="form-group">
                    <label class="form-label" for="moduleId">Module</label>
                    <select id="moduleId" name="moduleId" class="form-select" required>
                        <c:forEach items="${modules}" var="mod">
                            <option value="${mod.id}" <c:if test="${selectedModuleId == mod.id}">selected</c:if>><c:out value="${mod.icon} ${mod.name}"/></option>
                        </c:forEach>
                    </select>
                </div>
                <div class="form-group">
                    <label class="form-label" for="title">Title</label>
                    <input type="text" id="title" name="title" class="form-input" required placeholder="Topic title" value="<c:out value="${title}"/>">
                </div>
                <div class="form-group">
                    <label class="form-label" for="content">Content</label>
                    <textarea id="content" name="content" class="form-textarea" rows="8" required placeholder="Describe your question or topic..."><c:out value="${content}"/></textarea>
                </div>
                <button type="submit" class="btn btn-primary">Create topic</button>
                <a href="${pageContext.request.contextPath}/forum/home" class="btn btn-ghost" style="margin-left:8px;">Cancel</a>
            </form>
        </div>
    </main>
</div>
<t:footer/>
