<%--
  Created by IntelliJ IDEA.
  User: lengan
  Date: 3/13/26
  Time: 10:47 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>
<html>
<head>
    <title>ERROR</title>
</head>
<body>
<meta charset="UTF-8">
<link rel="stylesheet" href="${pageContext.request.contextPath}/mystyle.css">
    <c:if test="${not empty requestScope.ERROR_MESSAGE}">
        <p style="color: red;">${requestScope.ERROR_MESSAGE}</p>
    </c:if>
</body>
</html>
