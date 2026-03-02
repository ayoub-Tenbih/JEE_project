<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="Edit Module"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <div class="glass-card" style="max-width:480px;">
            <h1 style="margin-bottom:24px;">Edit module</h1>
            <form method="post" action="${pageContext.request.contextPath}/admin/modules/edit">
                <input type="hidden" name="id" value="${module.id}">
                <div class="form-group">
                    <label class="form-label" for="name">Name</label>
                    <input type="text" id="name" name="name" class="form-input" required value="<c:out value="${module.name}"/>">
                </div>
                <div class="form-group">
                    <label class="form-label" for="description">Description</label>
                    <textarea id="description" name="description" class="form-textarea" rows="3"><c:out value="${module.description}"/></textarea>
                </div>
                <div class="form-group">
                    <label class="form-label" for="icon">Icon</label>
                    <input type="text" id="icon" name="icon" class="form-input" value="<c:out value="${module.icon}"/>">
                </div>
                <div class="form-group">
                    <label class="form-label" for="color">Color</label>
                    <input type="text" id="color" name="color" class="form-input" value="<c:out value="${module.color}"/>">
                </div>
                <button type="submit" class="btn btn-primary">Save</button>
                <a href="${pageContext.request.contextPath}/admin/modules" class="btn btn-ghost" style="margin-left:8px;">Cancel</a>
            </form>
        </div>
    </main>
</div>
<t:footer/>
