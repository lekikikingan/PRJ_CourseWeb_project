<%--
  Created by IntelliJ IDEA.
  User: lengan
  Date: 3/13/26
  Time: 10:38 PM
  To change this template use File | Settings | File Templates.
--%>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%> <%-- avoid errot font --%>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8"> <%-- avoid errot font --%>
<%@ include file="header.jsp" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Dashboard</title>
</head>
<body>
<link rel="stylesheet" href="${pageContext.request.contextPath}/mystyle.css">

<div class="dashboard-container">
    <div class="dashboard-header">
        <c:if test="${not empty sessionScope.User}">
            <h1>Welcome back, <c:out value="${sessionScope.User.firstName}"/>!</h1>
            <p>Continue your learning journey with the courses you've enrolled in.</p>
        </c:if>
    </div>

<c:if test="${not empty requestScope.ERROR}">
    <div class="error-message">
        <p style="color: #dc3545; font-weight: bold;">
            <c:out value="${requestScope.ERROR}"/>
        </p>
    </div>
</c:if>

    <a href="MainController?action=viewprofile">update-profile</a><br>
    <a href="MainController?action=my-registration">My Registration</a>
    <c:if test="${not empty requestScope.SUCCESS_MESSAGE}">
        <div class="success-message">
            <p style="color: #28a745; font-weight: bold;">
                <c:out value="${requestScope.SUCCESS_MESSAGE}"/>
            </p>
        </div>
    </c:if>
    <div class="enrolled-section">
        <h2>My Courses</h2>

        <c:set var="enrolledCourses" value="${requestScope.ENROLLED_COURSES}"/>

        <c:if test="${not empty enrolledCourses}">
            <div class="course-grid">
                <c:forEach var="course" items="${enrolledCourses}">
                    <div class="enrolled-course-card">
                        <c:if test="${not empty course.thumbnailURL}">
                            <img src="${course.thumbnailURL}" alt="Course Thumbnail" class="course-thumbnail">
                        </c:if>
                        <c:if test="${empty course.thumbnailURL}">
                            <div class="course-thumbnail" style="background-color: #e9ecef; display: flex; align-items: center; justify-content: center; color: #999;">
                                No Image
                            </div>
                        </c:if>

                        <div class="course-card-body">
                            <h3><c:out value="${course.title}"/></h3>
                            <p><c:out value="${course.description}"/></p>

                            <div class="course-meta">
                                <span>Price: $<c:out value="${course.price}"/></span>
                                <span>Enrolled: <c:out value="${course.enrollmentDate}"/></span>
                            </div>

                            <div class="progress-section">
                                <div class="progress-label">
                                    <span>Progress</span>
                                    <span><c:out value="${course.progressPercent}"/>%</span>
                                </div>
                                <div class="progress-bar">
                                    <div class="progress-fill" style="width: ${course.progressPercent}%"></div>
                                </div>
                            </div>

                            <c:if test="${course.completed}">
                                <div class="completion-badge">✓ Completed</div>
                            </c:if>
                        </div>

                        <div class="course-card-actions">
                            <a href="${pageContext.request.contextPath}/MainController?action=view&courseID=${course.courseID}" class="btn-continue">
                                Learn
                                <%-- chỗ learn này chưa làm  --%>
                            </a>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:if>

        <c:if test="${empty enrolledCourses}">
            <div class="empty-state">
                <div class="empty-state-icon">📚</div>
                <p>You haven't enrolled in any courses yet.</p>
                <a href="${pageContext.request.contextPath}/MainController?action=HOME">Browse Courses</a>
            </div>
        </c:if>

        <c:if test="${not empty requestScope.ERROR_MESSAGE}">
            <div class="empty-state">
                <p style="color: #dc3545; font-weight: bold;">
                    <c:out value="${requestScope.ERROR_MESSAGE}"/>
                </p>
                <a href="${pageContext.request.contextPath}/MainController?action=HOME">Back to Home</a>
            </div>
        </c:if>
    </div>
</div>

<%@ include file="footer.jsp" %>
</body>
</html>
