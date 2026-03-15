<%--
  Created by IntelliJ IDEA.
  User: lengan
  Date: 3/13/26
  Time: 10:38 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
  <c:if test="${not empty sessionScope.User}">
      <h1>Welcome to Course, <c:out value="${sessionScope.User.firstName}"/>!</h1>
      <p>Here you can view your enrolled courses and manage your learning journey.</p>
  </c:if>
</body>
</html>
