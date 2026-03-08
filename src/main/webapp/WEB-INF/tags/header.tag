<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ attribute name="title" required="false" type="java.lang.String" %>
<%@ attribute name="titleKey" required="false" type="java.lang.String" %>
<%-- Force request locale from URL param first (so ?lang=en works), then from session --%>
<c:if test="${param.lang == 'en'}"><fmt:setLocale value="en" scope="request"/></c:if>
<c:if test="${param.lang == 'fr'}"><fmt:setLocale value="fr" scope="request"/></c:if>
<c:if test="${param.lang != 'en' && param.lang != 'fr'}"><fmt:setLocale value="${sessionScope['jakarta.servlet.jsp.jstl.fmt.locale']}" scope="request"/></c:if>
<c:set var="langAttr" value="en"/>
<c:if test="${sessionScope['jakarta.servlet.jsp.jstl.fmt.locale'] != null && sessionScope['jakarta.servlet.jsp.jstl.fmt.locale'].language == 'fr'}"><c:set var="langAttr" value="fr"/></c:if>
<c:if test="${param.lang == 'en'}"><c:set var="langAttr" value="en"/></c:if>
<c:if test="${param.lang == 'fr'}"><c:set var="langAttr" value="fr"/></c:if>
<c:choose>
  <c:when test="${not empty titleKey}"><fmt:message key="${titleKey}" var="headerTitleVar"/></c:when>
  <c:otherwise><c:set var="headerTitleVar" value="${title}"/></c:otherwise>
</c:choose>
<!DOCTYPE html>
<html lang="${langAttr}">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${headerTitleVar} — <fmt:message key="app.name"/></title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" crossorigin="anonymous">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/main.css">
    <script>window.FORUM_CTX = '${pageContext.request.contextPath}';</script>
</head>
<body>
