<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:header title="${topic.title}"/>
<t:navbar/>
<div class="conversation-layout">
    <aside class="sidebar-modules">
        <div class="sidebar-section-title"><fmt:message key="sidebar.sectionModules"/></div>
        <c:forEach items="${modules}" var="moduleItem">
            <a href="${pageContext.request.contextPath}/forum/module?id=${moduleItem.id}" class="sidebar-item ${topic.moduleId == moduleItem.id ? 'active' : ''}">
                <i class="fas fa-folder"></i>
                <span><c:out value="${moduleItem.name}"/></span>
                <span class="count">${moduleItem.topicCount}</span>
            </a>
        </c:forEach>
        <div class="sidebar-section-title"><fmt:message key="sidebar.sectionNav"/></div>
        <a href="${pageContext.request.contextPath}/forum/home" class="sidebar-item"><i class="fas fa-home"></i> <fmt:message key="sidebar.home"/></a>
        <c:if test="${not empty currentUser}">
            <a href="${pageContext.request.contextPath}/profile?id=${currentUser.id}" class="sidebar-item"><i class="fas fa-user"></i> <fmt:message key="sidebar.myProfile"/></a>
        </c:if>
    </aside>
    <div class="conversation-list-panel">
        <div class="conversation-list-header">
            <h2><i class="fas fa-comments"></i> <c:out value="${topic.moduleName}"/></h2>
            <a href="${pageContext.request.contextPath}/forum/topic/new?moduleId=${topic.moduleId}" class="btn btn-primary" style="width:100%;margin-bottom:8px;"><i class="fas fa-plus"></i> <fmt:message key="topic.newTopic"/></a>
        </div>
        <div class="conversation-list-section-title"><fmt:message key="module.subjects"/></div>
        <div class="conversation-list">
            <c:forEach items="${moduleTopics}" var="t">
                <a href="${pageContext.request.contextPath}/forum/topic?id=${t.id}" class="conversation-item ${t.id == topic.id ? 'active' : ''}">
                    <div class="avatar"><c:out value="${t.authorUsername != null && t.authorUsername.length() > 0 ? t.authorUsername.substring(0,1).toUpperCase() : '?'}"/></div>
                    <div class="conv-body">
                        <div class="conv-title"><c:out value="${t.title}"/></div>
                        <div class="conv-preview"><c:out value="${t.authorUsername}"/> · ${t.messageCount} <fmt:message key="topic.repliesCount"/></div>
                    </div>
                    <div class="conv-meta">
                        <div class="conv-time">${t.createdAt}</div>
                        <c:if test="${t.solved}"><span class="solved-badge"><fmt:message key="topic.solved"/></span></c:if>
                    </div>
                </a>
            </c:forEach>
        </div>
    </div>
    <div class="conversation-panel">
        <div class="conversation-header">
            <div>
                <div class="topic-title"><c:out value="${topic.title}"/></div>
                <div class="topic-meta"><c:out value="${topic.authorUsername}"/> · ${topic.views} <fmt:message key="topic.viewsShort"/> · ${topic.messageCount} <fmt:message key="topic.repliesCount"/> <c:if test="${topic.solved}">· <span class="solved-badge"><fmt:message key="topic.solved"/></span></c:if></div>
            </div>
            <div class="header-actions">
                <c:if test="${currentUser.id == topic.authorId or currentUser.role.name == 'ADMIN'}">
                    <form method="post" action="${pageContext.request.contextPath}/forum/topic/delete" style="display:inline;" data-confirm="<fmt:message key="topic.deleteTopicConfirm"/>" onsubmit="return confirm(this.getAttribute('data-confirm'));">
                        <input type="hidden" name="id" value="${topic.id}">
                        <button type="submit" class="btn btn-ghost" style="color:var(--danger);padding:6px 12px;"><i class="fas fa-trash-alt"></i></button>
                    </form>
                </c:if>
            </div>
        </div>
        <div class="chat-area">
            <div class="bubble-wrapper">
                <div class="bubble-sender"><c:out value="${topic.authorUsername}"/></div>
                <div class="chat-bubble incoming" style="white-space:pre-wrap;"><c:out value="${topic.content}"/></div>
                <div class="bubble-time">${topic.createdAt}</div>
            </div>
            <c:forEach items="${messages}" var="msg">
                <div class="bubble-wrapper ${msg.authorId == currentUser.id ? 'outgoing' : 'incoming'}">
                    <div class="bubble-sender"><c:out value="${msg.authorUsername}"/></div>
                    <div class="chat-bubble ${msg.authorId == currentUser.id ? 'outgoing' : 'incoming'} ${msg.accepted ? 'accepted' : ''}">
                        <c:if test="${msg.accepted}"><span class="accepted-ribbon"><fmt:message key="topic.accepted"/></span></c:if>
                        <div style="display:flex;align-items:flex-start;justify-content:space-between;gap:12px;flex-wrap:wrap;">
                            <span><c:out value="${msg.content}"/></span>
                            <span style="display:flex;gap:6px;">
                                <c:if test="${(currentUser.id == topic.authorId or currentUser.role.name == 'ADMIN') and not topic.solved}">
                                    <form method="post" action="${pageContext.request.contextPath}/forum/message/accept" style="display:inline;">
                                        <input type="hidden" name="id" value="${msg.id}">
                                        <input type="hidden" name="topicId" value="${topic.id}">
                                        <button type="submit" class="btn btn-ghost" style="padding:4px 8px;font-size:0.8rem;"><i class="fas fa-check"></i></button>
                                    </form>
                                </c:if>
                                <c:if test="${currentUser.id == msg.authorId or currentUser.role.name == 'ADMIN'}">
                                    <form method="post" action="${pageContext.request.contextPath}/forum/message/delete" style="display:inline;" data-confirm="<fmt:message key="topic.deleteMessageConfirm"/>" onsubmit="return confirm(this.getAttribute('data-confirm'));">
                                        <input type="hidden" name="id" value="${msg.id}">
                                        <input type="hidden" name="topicId" value="${topic.id}">
                                        <button type="submit" class="btn btn-ghost" style="padding:4px 8px;font-size:0.8rem;color:var(--danger);"><i class="fas fa-trash-alt"></i></button>
                                    </form>
                                </c:if>
                            </span>
                        </div>
                        <div class="bubble-time">${msg.createdAt}</div>
                    </div>
                </div>
            </c:forEach>
        </div>
        <c:if test="${not topic.solved}">
            <div class="message-input-bar">
                <form method="post" action="${pageContext.request.contextPath}/forum/topic?id=${topic.id}" style="flex:1;display:flex;align-items:flex-end;gap:12px;">
                    <input type="hidden" name="id" value="${topic.id}">
                    <div class="input-wrap" style="flex:1;">
                        <textarea name="content" rows="1" required placeholder="<fmt:message key="topic.yourMessage"/>" style="flex:1;"></textarea>
                        <div class="input-actions">
                            <button type="button" title="<fmt:message key="topic.attach"/>"><i class="fas fa-paperclip"></i></button>
                            <button type="button" title="<fmt:message key="topic.emoji"/>"><i class="fas fa-smile"></i></button>
                            <button type="button" title="<fmt:message key="topic.audio"/>"><i class="fas fa-microphone"></i></button>
                        </div>
                    </div>
                    <button type="submit" class="btn-send" title="<fmt:message key="topic.send"/>"><i class="fas fa-paper-plane"></i></button>
                </form>
            </div>
        </c:if>
    </div>
</div>
<script src="${pageContext.request.contextPath}/assets/js/async-polling.js"></script>
<script>
(function(){
  var topicId = ${topic.id};
  var lastTs = '<c:out value="${lastMessageTimestamp}"/>';
  if(typeof startMessagePolling === 'function') startMessagePolling(topicId, lastTs);
})();
</script>
<t:footer/>
