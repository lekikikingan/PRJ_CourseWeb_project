<%--
  Created by IntelliJ IDEA.
  User: lengan
  Date: 3/20/26
  Time: 8:26 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>
<html>
<head>
    <title>Check Email</title>
</head>
<body>
    <h3>
        <c:if test="${not empty requestScope.EMAIL}">
            <p style="color: blue;">${requestScope.EMAIL}</p>
        </c:if>

    </h3>
</body>
</html>
