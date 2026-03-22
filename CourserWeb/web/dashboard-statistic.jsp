<%--
  Created by IntelliJ IDEA.
  User: lengan
  Date: 3/19/26
  Time: 7:27 PM
  To change this template use File | Settings | File Templates.
--%>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Admin Dashboard Statistic</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/mystyle.css">
</head>
<body>
<li><a href="<%= request.getContextPath() %>/MainController?action=HOME">Home</a></li>
<li><a href="<%= request.getContextPath() %>/MainController?action=logout">Logout</a></li>
<div class="stats-page-container">
    <div class="stats-page-header">
        <h1>Statistics Dashboard</h1>
        <p>Overview of platform performance and usage.</p>
    </div>


    <c:if test="${not empty requestScope.ERROR}">
        <div class="flash-message flash-error">
            <c:out value="${requestScope.ERROR}"/>
        </div>
    </c:if>

    <!-- Top summary stats: these need to be set in controller -->
    <!-- Expect: TOTAL_USERS, TOTAL_COURSES, TOTAL_ENROLLMENTS, TOTAL_REVENUE -->
    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-label">Total Users: </div>
            <div class="stat-value">
                <c:out value="${requestScope.TOTAL_USERS != null ? requestScope.TOTAL_USERS : 0}"/>
            </div>
        </div>
        <div class="stat-card">
            <div class="stat-label">Total Courses: </div>
            <div class="stat-value">
                <c:out value="${requestScope.TOTAL_COURSES != null ? requestScope.TOTAL_COURSES : 0}"/>
            </div>
        </div>
        <div class="stat-card">
            <table border="1">
                <c:if test="${requestScope.USERS_PER_COURSE != null}">
                    <thead>
                    <tr>
                        <th>Course</th>
                        <th>Total Users</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="entry" items="${requestScope.USERS_PER_COURSE}">
                        <tr>
                            <td><c:out value="${entry.courseName}"/></td>
                            <td><c:out value="${entry.totalRegistrations}"/></td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </c:if>
            </table>
    </div>


    <!-- Top courses section -->
    <!-- Expect: TOP_COURSES: List\<Course\> with fields title, price, totalStudents, totalRevenue -->
    <div class="stats-section">
        <h2>Top Courses</h2>
        <c:if test="${empty requestScope.TOP_COURSES}">
            <p class="empty-note">No course statistics available.</p>
        </c:if>
        <c:if test="${not empty requestScope.TOP_COURSES}">
            <table class="stats-table">
                <thead>
                <tr>
                    <th>\#</th>
                    <th>Course</th>
                    <th>Price</th>
                    <th>Students</th>
                    <th>Revenue</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="c" items="${requestScope.TOP_COURSES}" varStatus="st">
                    <tr>
                        <td><c:out value="${st.index + 1}"/></td>
                        <td><c:out value="${c.title}"/></td>
                        <td>$<c:out value="${c.price}"/></td>
                        <td><c:out value="${c.totalStudents}"/></td>
                        <td>$<c:out value="${c.totalRevenue}"/></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:if>
    </div>

    <!-- Latest registrations section -->
    <!-- Expect: LATEST_ENROLLMENTS: List\<EnrollmentStatistic\> with userEmail, courseTitle, enrolledAt, amount -->

</div>

<%@ include file="footer.jsp" %>
</body>
</html>
