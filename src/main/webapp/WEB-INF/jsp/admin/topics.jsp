<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="Manage Topics"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <h1 style="margin-bottom:24px;">All topics</h1>
        <form method="get" action="${pageContext.request.contextPath}/admin/topics" style="margin-bottom:20px;display:flex;gap:8px;flex-wrap:wrap;">
            <input type="text" name="q" class="form-input" placeholder="Search by title..." value="<c:out value="${search}"/>" style="max-width:240px;">
            <select name="moduleId" class="form-select" style="max-width:200px;">
                <option value="">All modules</option>
                <c:forEach items="${modules}" var="moduleItem">
                    <option value="${moduleItem.id}" <c:if test="${moduleIdFilter == moduleItem.id}">selected</c:if>><c:out value="${moduleItem.name}"/></option>
                </c:forEach>
            </select>
            <button type="submit" class="btn btn-primary">Filter</button>
        </form>
        <div class="glass-card">
            <table style="width:100%;border-collapse:collapse;">
                <thead><tr style="text-align:left;border-bottom:1px solid var(--glass-border);"><th style="padding:12px 0;">Topic</th><th>Module</th><th>Author</th><th>Replies</th><th>Solved</th></tr></thead>
                <tbody>
                    <c:forEach items="${topics}" var="t">
                        <tr style="border-bottom:1px solid var(--glass-border);">
                            <td style="padding:12px 0;"><a href="${pageContext.request.contextPath}/forum/topic?id=${t.id}" style="color:inherit;"><c:out value="${t.title}"/></a></td>
                            <td><c:out value="${t.moduleName}"/></td>
                            <td><c:out value="${t.authorUsername}"/></td>
                            <td>${t.messageCount}</td>
                            <td><c:if test="${t.solved}">Yes</c:if></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </main>
</div>
<t:footer/>
