<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="${topic.title}"/>
<t:navbar/>
<div class="main-layout">
    <t:sidebar/>
    <main class="main-content">
        <div class="glass-card" style="margin-bottom:24px;">
            <div style="display:flex;align-items:center;gap:12px;margin-bottom:16px;">
                <div class="avatar avatar-lg"><c:out value="${topic.authorUsername != null && topic.authorUsername.length() > 0 ? topic.authorUsername.substring(0,1).toUpperCase() : '?'}"/></div>
                <div>
                    <div style="font-weight:600;"><c:out value="${topic.authorUsername}"/></div>
                    <div style="font-size:0.8rem;color:var(--text-muted);"><c:out value="${topic.createdAt}"/></div>
                </div>
                <a href="${pageContext.request.contextPath}/forum/module?id=${topic.moduleId}" class="module-badge" style="margin-left:auto;"><c:out value="${topic.moduleName}"/></a>
                <c:if test="${topic.solved}"><span class="solved-badge">Solved</span></c:if>
                <span style="font-size:0.85rem;color:var(--text-muted);">${topic.views} views · ${topic.messageCount} replies</span>
                <c:if test="${currentUser.id == topic.authorId or currentUser.role.name == 'ADMIN'}">
                    <form method="post" action="${pageContext.request.contextPath}/forum/topic/delete" style="margin-left:auto;" onsubmit="return confirm('Delete this topic?');">
                        <input type="hidden" name="id" value="${topic.id}">
                        <button type="submit" class="btn btn-ghost" style="color:var(--danger);">Delete</button>
                    </form>
                </c:if>
            </div>
            <h1 style="font-size:1.5rem;margin-bottom:12px;"><c:out value="${topic.title}"/></h1>
            <div style="color:var(--text-secondary);line-height:1.7;white-space:pre-wrap;"><c:out value="${topic.content}"/></div>
        </div>
        <h2 style="margin-bottom:16px;font-size:1.1rem;">Replies</h2>
        <div id="messages-container">
            <c:forEach items="${messages}" var="msg">
                <div class="glass-card message-card <c:if test="${msg.accepted}">accepted</c:if>" style="margin-bottom:12px;">
                    <c:if test="${msg.accepted}"><span class="accepted-ribbon">Accepted</span></c:if>
                    <div style="display:flex;align-items:center;gap:10px;margin-bottom:12px;">
                        <div class="avatar"><c:out value="${msg.authorUsername != null && msg.authorUsername.length() > 0 ? msg.authorUsername.substring(0,1).toUpperCase() : '?'}"/></div>
                        <div style="flex:1;">
                            <div style="font-weight:600;"><c:out value="${msg.authorUsername}"/></div>
                            <div style="font-size:0.75rem;color:var(--text-muted);"><c:out value="${msg.createdAt}"/></div>
                        </div>
                        <c:if test="${(currentUser.id == topic.authorId or currentUser.role.name == 'ADMIN') and not topic.solved}">
                            <form method="post" action="${pageContext.request.contextPath}/forum/message/accept" style="margin:0;">
                                <input type="hidden" name="id" value="${msg.id}">
                                <input type="hidden" name="topicId" value="${topic.id}">
                                <button type="submit" class="btn btn-primary" style="padding:6px 12px;font-size:0.8rem;">Accept</button>
                            </form>
                        </c:if>
                        <c:if test="${currentUser.id == msg.authorId or currentUser.role.name == 'ADMIN'}">
                            <form method="post" action="${pageContext.request.contextPath}/forum/message/delete" style="margin:0;" onsubmit="return confirm('Delete this message?');">
                                <input type="hidden" name="id" value="${msg.id}">
                                <input type="hidden" name="topicId" value="${topic.id}">
                                <button type="submit" class="btn btn-ghost" style="color:var(--danger);padding:6px 12px;">Delete</button>
                            </form>
                        </c:if>
                    </div>
                    <div style="color:var(--text-secondary);line-height:1.7;"><c:out value="${msg.content}"/></div>
                </div>
            </c:forEach>
        </div>
        <c:if test="${not topic.solved}">
            <div class="glass-card" style="margin-top:24px;">
                <h3 style="margin-bottom:12px;">Add a reply</h3>
                <form method="post" action="${pageContext.request.contextPath}/forum/topic?id=${topic.id}">
                    <input type="hidden" name="id" value="${topic.id}">
                    <div class="form-group">
                        <label class="form-label" for="content">Message</label>
                        <textarea id="content" name="content" class="form-textarea" rows="4" required placeholder="Write your reply..."></textarea>
                    </div>
                    <button type="submit" class="btn btn-primary">Post reply</button>
                </form>
            </div>
        </c:if>
        <script src="${pageContext.request.contextPath}/assets/js/async-polling.js"></script>
        <script>
        (function(){
          var topicId = ${topic.id};
          var lastTs = '<c:out value="${lastMessageTimestamp}"/>';
          if(typeof startMessagePolling === 'function') startMessagePolling(topicId, lastTs);
        })();
        </script>
    </main>
</div>
<t:footer/>
