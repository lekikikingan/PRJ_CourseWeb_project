<%-- 
    Document   : login
    Created on : Jan 30, 2026, 10:37:11 AM
    Author     : Windows
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="header.jsp"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng Nhập Tài Khoản</title>
    <link rel="stylesheet" href="<%= request.getContextPath()%>/mystyle.css">
</head>
<body>
<div class="login-page-wrapper">

    <div class="login-card">
        <div class="login-header">
            <div class="brand-logo-placeholder">LOGO</div>
            <h1>Login</h1>
        </div>
        <c:if test="${not empty errorMessage}">
        <div class="error-message">
            <c:out value="${errorMessage}" />
        </div>

        </c:if>
        <form action="MainController" method="post" onsubmit="return validateForm()">
            <div class="form-group">
                <label for="email" class="form-label">Email</label>
                <input type="text" id="email" name="email" class="form-input" value="${param.email}">
                <small id="emailError" style="color: #e74c3c"></small>
            </div>
            <div class="form-group">
                <label for="password" class="form-label">Password</label>
                <input type="password" id="password" name="password" class="form-input">
                <small id="passwordError" style="color: #e74c3c"></small>
            </div>
            <button type="submit" value="login" name="action" class="btn-primary">Đăng Nhập</button>
        </form>
        <script>
            function validateForm() {
                valid = true;
                let email = document.getElementById("email").value.trim();
                let password = document.getElementById("password").value.trim();

                let emailError = document.getElementById("emailError");
                emailError.innerText = "";
                let passwordError = document.getElementById("passwordError");
                passwordError.innerText = "";

                let emailPattern = /^[a-zA-Z0-9._%+-]+@gmail\.com$/;

                if (email === "") {
                    emailError.innerText = "Vui long nhap email";
                    valid = false;
                } else if (!emailPattern.test(email)) {
                    emailError.innerText = "Vui long nhap dung dinh dang co duoi: @gmail.com";
                    valid = false;
                }

                if (password === "") {
                    passwordError.innerText = "Vui long nhap password";
                    valid = false;
                }
                return valid;
            }
        </script>
    </body>
</html>
