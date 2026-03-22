<%--
  Created by IntelliJ IDEA.
  User: lengan
  Date: 3/17/26
  Time: 3:29 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@include file="header.jsp"%>
<html>
<head>
    <title>Title</title>
</head>
<body>
<li><a href="<%= request.getContextPath() %>/MainController?action=HOME">Home</a></li>
<li><a href="<%= request.getContextPath() %>/MainController?action=logout">Logout</a></li>
<li><a href="<%= request.getContextPath() %>/MainController?action=AdminManageCourses">Courses Managemrnt</a></li>
<li><a href="<%= request.getContextPath() %>/MainController?action=AdminManageUsers">Users Managemrnt</a></li>
<li><a href="<%= request.getContextPath() %>/MainController?action=statistic">Dashboard Statistic</a></li>
</body>
</html>
