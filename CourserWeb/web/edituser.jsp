<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
    Document   : editUser
    Created on : Mar 14, 2026, 2:08:50 PM
    Author     : Windows
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
    <li><a href="<%= request.getContextPath() %>/MainController?action=HOME">Home</a></li>
    <li><a href="<%= request.getContextPath() %>/MainController?action=logout">Logout</a></li>
        <h2>Edit User</h2>
        <c:set var="user" value="${requestScope.USER}"/>
            <c:if test="${not empty user}">
                <form action="MainController" method="post">

                    <input type="hidden" name="id" value="${user.userId}">

                    Email:
                    <input type="text" name="email" value="${user.email}">
                    <br><br>

                    First Name:
                    <input type="text" name="firstName" value="${user.firstName}">
                    <br><br>

                    Last Name:
                    <input type="text" name="lastName" value="${user.lastName}">
                    <br><br>


                    Phone:
                    <input type="text" name="phoneNumber" value="${user.phoneNumber}">
                    <br><br>

                    Role:
                    <input type="number" name="roleID" value="${user.roleID}">
                    <br><br>

                    Status:
                    <input type="checkbox" name="isActive" ${user.active ? "checked" : ""}>
                    <br><br>

                    <input type="submit" value="Update User" name="action">


                </form>

            </c:if>


    </body>
</html>
