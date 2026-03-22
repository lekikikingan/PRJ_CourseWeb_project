<%-- 
    Document   : addUser
    Created on : Mar 14, 2026, 2:09:43 PM
    Author     : Windows
--%>

<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%> <%-- avoid errot font --%>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8"> <%-- avoid errot font --%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
    <li><a href="<%= request.getContextPath() %>/MainController?action=HOME">Home</a></li>
    <li><a href="<%= request.getContextPath() %>/MainController?action=logout">Logout</a></li>
        <h2>Add User</h2>

        <form action="MainController" method="post">

            Email:
            <input type="text" name="email">
            <br>

            Password:
            <input type="text" name="password">
            <br>

            Phone:
            <input type="text" name="phoneNumber">
            <br>

            First Name:
            <input type="text" name="firstName">
            <br>

            Last Name:
            <input type="text" name="lastName">
            <br>

            Day of Birth:
            <input type="date" name="dayofbirth">
            <br>

            Role:
            <input type="number" name="roleID">
            <br>

            <input type="submit" value="Add User" name="action">
            <c:if test="${not empty requestScope.ERROR}">
                <p style="color: red;">${requestScope.ERROR}</p>
            </c:if>
        </form>>
    </body>
</html>
