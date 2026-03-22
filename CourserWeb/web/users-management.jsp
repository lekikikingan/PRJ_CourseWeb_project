<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<html>
    <head>
        <title>User List</title>
    </head>

    <body>
    <li><a href="admindashboard.jsp">Home</a></li>
        <h2>User List</h2>
        <c:if test="${not empty requestScope.ERROR}">
            <p style="color: red;">${requestScope.ERROR}</p>
        </c:if>

        <c:if test="${not empty requestScope.SUCCESS_MESSAGE}">
            <div class="success-message">
                <p style="color: #28a745; font-weight: bold;">
                    <c:out value="${requestScope.SUCCESS_MESSAGE}"/>
                </p>
            </div>
        </c:if>

        <a href="adduser.jsp">Add User</a>

        <br><br>

        <table border="1">

            <tr>
                <th>ID</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Email</th>
                <th>Phone</th>
                <th>Role</th>
                <th>Status</th>
                <th>Action</th>
            </tr>

            <c:forEach var="user" items="${requestScope.USER_LIST}">

                <tr>

                    <td>${user.userId}</td>

                    <td>${user.firstName}</td>

                    <td>${user.lastName}</td>


                    <td>${user.email}</td>

                    <td>${user.phoneNumber}</td>

                    <td>${user.roleID}</td>

                    <td>${user.active}</td>

                    <td>

                        <a href="MainController?action=edit-user&id=${user.userId}">Edit</a>

                        |

                        <a href="MainController?action=delete-user&id=${user.userId}"
                           onclick="return confirm('Delete this user?');">
                            Delete
                        </a>

                    </td>

                </tr>

            </c:forEach>

        </table>

    </body>
</html>