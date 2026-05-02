<%--
  Created by IntelliJ IDEA.
  User: lengan
  Date: 3/13/26
  Time: 10:50 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>
<html>
<head>
    <title>Course Detail</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/mystyle.css">
</head>
<body>
<c:if test="${not empty requestScope.ERROR}">
    <p style="color: red;">${requestScope.ERROR}</p>
</c:if>

<c:set var="course" value="${requestScope.COURSE_DETAIL}" />
<c:if test="${not empty course}">

    <div class="subject-list">
        <div class="subject-card">
            <form action="MainController" method="POST">
            <div class="subject-card-body">

                <h2 class="subject-title"><c:out value="${course.title}"/></h2>
                <p class="muted"><c:out value="${course.description}"/></p>
                <p class="muted">Created: <c:out value="${course.createdAt}"/></p>
                <p class="muted">Updated: <c:out value="${course.updateAt}"/></p>
                <p class="muted">Status: <c:out value="${course.status}"/></p>
                <p class="muted">Price: $<c:out value="${course.price}"/></p>
                <c:if test="${not empty course.thumbnailUrl}">
                    <img src="${course.thumbnailUrl}" alt="Course Thumbnail" style="width:100%;border-radius:8px;margin-top:16px;">
                </c:if>
            </div>
            <input type="hidden" name="price" value="${course.price}">
            <input type="hidden" name="courseID" value="${course.courseID}">
            <div class="subject-card-actions">
                <input type="submit" value="enroll" name="action" class="btn-primary">
            </div>
                <div class="subject-card-actions">
                    <input type="submit" value="${course.price}" name="price" >
                    <input type="submit" value="order" name="action" class="btn-primary">
                </div>
            </form>
            <c:if test="${not empty requestScope.ERROR_MESSAGE}">
                <p style="color: red;">${requestScope.ERROR_MESSAGE}</p>
            </c:if>
        </div>
    </div>

</c:if>

</body>
</html>
