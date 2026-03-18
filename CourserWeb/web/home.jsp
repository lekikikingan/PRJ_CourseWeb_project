<%@page import="dto.User"%>
<%--
  Created by IntelliJ IDEA.
  User: lengan
  Date: 1/25/26
  Time: 5:34 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>
<html>
<head>
    <title>HOME</title>
</head>
<body>
<meta charset="UTF-8">
<link rel="stylesheet" href="${pageContext.request.contextPath}/mystyle.css">
<c:if test="${requestScope.ERROR}">
    <p style="color: red;">${requestScope.ERROR}</p>
</c:if>
<c:set var="user" value="${sessionScope.User}" />
<c:set var="courseList" value="${requestScope.COURSE_LIST}" />
<c:if test="${not empty requestScope.ERROR_MESSAGE}">
    <p style="color: red;">${requestScope.ERROR_MESSAGE}</p>
</c:if>

<c:if test="${not empty courseList}">
    <div class="subject-list">
        <c:forEach var="course" items="${courseList}">
            <div class="subject-card">
                <div class="subject-card-body">
                    <h2 class="subject-title"><c:out value="${course.title}"/></h2>
                    <p class="muted"><c:out value="${course.description}"/></p>
                </div>
                <div class="subject-card-actions">
                    <a href="${pageContext.request.contextPath}/MainController?action=view&courseID=${course.courseID}" class="btn">View</a>
                </div>
            </div>
        </c:forEach>
    </div>
</c:if>
</body>
</html>
