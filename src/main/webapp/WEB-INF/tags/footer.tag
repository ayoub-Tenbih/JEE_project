<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<footer style="text-align:center;padding:24px;color:var(--text-muted);font-size:0.85rem;margin-top:48px;">
    &copy; ${java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)} <fmt:message key="footer.copyright"/>
</footer>
</body>
</html>
