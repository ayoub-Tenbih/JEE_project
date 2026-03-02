(function() {
  var ctx = typeof window.FORUM_CTX !== 'undefined' ? window.FORUM_CTX : '';
  if (!ctx && typeof document !== 'undefined') {
    var meta = document.querySelector('meta[name="forum-context-path"]');
    if (meta && meta.getAttribute('content')) ctx = meta.getAttribute('content');
  }

  window.startNotificationPolling = function(userId) {
    setInterval(async function() {
      try {
        var res = await fetch(ctx + '/api/notifications/count');
        var data = await res.json();
        var badge = document.getElementById('notif-count');
        if (badge) {
          badge.textContent = data.count;
          badge.style.display = data.count > 0 ? 'flex' : 'none';
        }
      } catch(e) { console.warn('Notification poll failed', e); }
    }, 30000);
  };

  window.startMessagePolling = function(topicId, lastTimestamp) {
    var lastTs = lastTimestamp || '';
    var messagesContainer = document.getElementById('messages-container');
    if (!messagesContainer) return;

    setInterval(async function() {
      try {
        var url = ctx + '/api/topic/messages?topicId=' + encodeURIComponent(topicId) + '&after=' + encodeURIComponent(lastTs);
        var res = await fetch(url);
        var messages = await res.json();
        if (messages && messages.length > 0) {
          messages.forEach(function(msg) {
            var el = createMessageElement(msg);
            messagesContainer.appendChild(el);
          });
          lastTs = messages[messages.length - 1].createdAt || lastTs;
          if (messagesContainer.lastElementChild) {
            messagesContainer.lastElementChild.scrollIntoView({ behavior: 'smooth' });
          }
        }
      } catch(e) { console.warn('Message poll failed', e); }
    }, 10000);
  };

  function createMessageElement(msg) {
    var div = document.createElement('div');
    div.className = 'glass-card message-card animate-in';
    var username = (msg.authorUsername || '?').charAt(0).toUpperCase();
    var content = escapeHtml(msg.content || '');
    var author = escapeHtml(msg.authorUsername || '');
    var createdAt = escapeHtml(msg.createdAt || '');
    div.innerHTML = 
      '<div style="display:flex;align-items:center;gap:10px;margin-bottom:12px">' +
        '<div class="avatar">' + username + '</div>' +
        '<div><div style="font-weight:600">' + author + '</div>' +
        '<div style="font-size:0.75rem;color:var(--text-muted)">' + createdAt + '</div></div>' +
        '<span style="background:rgba(6,182,212,0.2);color:var(--accent);padding:2px 8px;border-radius:6px;font-size:0.7rem;margin-left:auto">NEW</span>' +
      '</div>' +
      '<div style="color:var(--text-secondary);line-height:1.7">' + content + '</div>';
    return div;
  }

  function escapeHtml(text) {
    var div = document.createElement('div');
    div.appendChild(document.createTextNode(text));
    return div.innerHTML;
  }

  window.createMessageElement = createMessageElement;
  window.escapeHtml = escapeHtml;
})();
