<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Reset Password</title>
    <link rel="stylesheet" href="forgot.css"/>
</head>
<body>
<div class="forgot-container">
    <h2>Reset Password</h2>
    <form action="ResetPasswordServlet" method="post">
        <input type="password" name="password" placeholder="New Password" required />
        <input type="password" name="confirmPassword" placeholder="Confirm Password" required />
        <button type="submit">Update Password</button>
    </form>
</div>
</body>
</html>
