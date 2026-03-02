<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="Forbidden"/>
<t:navbar/>
<div style="min-height:60vh;display:flex;align-items:center;justify-content:center;flex-direction:column;padding:24px;">
    <div class="glass-card" style="text-align:center;max-width:480px;">
        <h1 style="font-size:4rem;margin-bottom:16px;">403</h1>
        <h2 style="margin-bottom:12px;">Access denied</h2>
        <p style="color:var(--text-secondary);margin-bottom:24px;">You don't have permission to view this page.</p>
        <a href="${pageContext.request.contextPath}/forum/home" class="btn btn-primary">Go to Home</a>
    </div>
</div>
<t:footer/>
