<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Forgot Password</title>
    <link rel="stylesheet" href="forgot.css"/>
</head>
<body>
<div class="forgot-container">
    <h2>Forgot your password?</h2>
    <p>Enter your username or email to reset your password.</p>
    <form action="ForgotPasswordServlet" method="post">
        <input type="text" name="userNameOrEmail" placeholder="Username or Email" required />
        <button type="submit">Submit</button>
    </form>
    <p><a href="User_login.jsp">Back to Login</a></p>
</div>
</body>
</html>
