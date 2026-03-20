<%--
  Created by IntelliJ IDEA.
  User: lengan
  Date: 3/18/26
  Time: 8:44 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@include file="header.jsp"%>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<html>
<head>
    <meta charset="UTF-8">
    <title>Change-Profile</title>
</head>
<body>
    <c:set var="user" value="${requestScope.USER_INFO}" />
    <c:if test="${not empty user}">
        <h2>Change Profile</h2>
        <form action="MainController" method="post">
            <label for="firstname">FirstName:</label><br>
            <input type="text" id="firstname" name="firstname" value="${user.firstName}" ><br><br>
            <label for="lastname">LirstName:</label><br>
            <input type="text" id="lastname" name="lastname" value="${user.lastName}" ><br><br>
            <label for="email">Email:</label><br>
            <input type="email" id="email" name="email" value="${user.email}" ><br><br>
            <label for="password">New Password:</label><br>
            <input type="password" id="password" name="password"><br><br>
            <label for="phone">Phone:</label><br>
            <input type="text" id="phone" name="phone" value="${user.phoneNumber}" ><br><br>
            <label for="avatar">Avatar:</label><br>
            <input type="text" id="avatar" name="avatar" value="${user.avatarUrl}" ><br><br>
            <label for="date">Date Of Birth:</label><br>
            <input type="text" id="date" name="date" value="${user.dateOfBirth}" ><br><br>

            <input type="submit" value="Update Profile" name="action">
        </form>

    </c:if>
</body>
</html>
