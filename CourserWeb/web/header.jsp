<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<header class="site-header">
    <div class="header-inner">
        <a class="brand" href="<%= request.getContextPath() %>/MainController?action=HOME">FUH University</a>
        <nav class="site-nav" aria-label="Main navigation">
            <ul>
                <li><a href="<%= request.getContextPath() %>/MainController?action=HOME">Home</a></li>
                <c:if test="${not empty sessionScope.User}">

                    <li><a href="<%= request.getContextPath() %>/MainController?action=my-learning">My Learning</a></li>
                    <li><a href="<%= request.getContextPath() %>/MainController?action=logout">Logout</a></li>
                </c:if>
                <c:if test="${empty sessionScope.User}">
                    <li><a href="<%= request.getContextPath() %>/MainController?action=viewregister">Register</a></li>
                    <li><a href="<%= request.getContextPath() %>/MainController?action=viewlogin">Login</a></li>
                </c:if>
            </ul>
        </nav>
    </div>
</header>