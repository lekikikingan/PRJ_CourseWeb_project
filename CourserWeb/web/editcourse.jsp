<%-- 
    Document   : editcourse
    Created on : Mar 14, 2026, 3:41:23 PM
    Author     : Windows
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
    <li><a href="<%= request.getContextPath() %>/MainController?action=HOME">Home</a></li>
    <li><a href="<%= request.getContextPath() %>/MainController?action=logout">Logout</a></li>
    <c:set var="course" value="${requestScope.COURSE}" />
    <c:if test="${not empty course}">
        <form action="MainController" method="post">

            <input type="hidden" name="courseID" value="${course.courseID}">

            Instructor ID:
            <input type="text" name="instructorID" value="${course.instructorID}"><br>

            Category ID:
            <input type="text" name="categoryID" value="${course.categoryID}"><br>

            Title:
            <input type="text" name="title" value="${course.title}"><br>

            Description:
            <textarea name="description">${course.description}</textarea><br>

            Price:
            <input type="text" name="price" value="${course.price}"><br>

            Thumbnail URL:
            <input type="text" name="thumbnailURL" value="${course.thumbnailUrl}"><br>

            Status:
            <select name="status">

                <option value="OPEN"
                        <c:if test="${course.status == 'OPEN'}">selected</c:if>>
                    ACTIVE
                </option>

                <option value="INACTIVE"
                        <c:if test="${course.status == 'INACTIVE'}">selected</c:if>>
                    INACTIVE
                </option>

            </select>

            <br>

            <input type="submit" value="Update Course" name="action">

        </form>

    </c:if>

    </body>
</html>
