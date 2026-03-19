<%--
  Created by IntelliJ IDEA.
  User: lengan
  Date: 3/19/26
  Time: 1:03 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>
<html>
<head>
    <title>My Course Registrations</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/mystyle.css">
</head>
<body>
    <div class="subject-list">
        <h2 class="page-title">My Course Registrations</h2>

        <c:if test="${not empty ERROR}">
            <p class="error-message">${ERROR}</p>
        </c:if>

        <c:set var="registrations" value="${requestScope.COURSE_REGISTRATION_LIST}" />

        <c:if test="${not empty registrations}">
            <c:forEach var="reg" items="${registrations}">
                <div class="subject-card">
                    <div class="subject-card-body">
                        <h3 class="subject-title">
                            <c:out value="${reg.title}"/>
                        </h3>

                        <c:if test="${not empty reg.thumbnailUrl}">
                            <img src="${reg.thumbnailUrl}"
                                 alt="Course Thumbnail"
                                 style="width:100%;border-radius:8px;margin-top:12px;">
                        </c:if>

                        <p class="muted">
                            Registered on:
                            <span><c:out value="${reg.orderDate}"/></span>
                        </p>
                        <p class="muted">
                            Status:
                            <span><c:out value="${reg.status}"/></span>
                        </p>
                        <p class="muted">
                            Price:
                            <span>$<c:out value="${reg.price}"/></span>
                        </p>
                    </div>
                    <div class="subject-card-actions">
                        <a href="${pageContext.request.contextPath}/MainController?action=view&courseID=${reg.courseID}"
                           class="btn">
                            View course
                        </a>
                    </div>
                </div>
            </c:forEach>
        </c:if>
    </div>
</body>
</html>
