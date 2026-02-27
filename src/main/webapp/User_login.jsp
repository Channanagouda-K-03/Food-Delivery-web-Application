<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login | FoodieExpress</title>

<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link rel="stylesheet" href="login.css">
</head>
<body>

<div class="login-container">
    <div class="form-section">
        <h1>FoodieExpress</h1>
        <p>Welcome back! Please login to your account.</p>

        <form action="User_LoginServlet" method="post">
            <div class="input-group">
                <i class="fas fa-envelope"></i>
                <input type="text" placeholder="Email or Username" name="userName" required>
            </div>
            <div class="input-group">
                <i class="fas fa-lock"></i>
                <input type="password" placeholder="Password" name="password" required>
            </div>

            <div class="options">
                <label><input type="checkbox"> Remember me</label>
                <a href="ForgotPassword.jsp">Forgot Password?</a>
            </div>

            <button type="submit" class="login-btn">Login</button>
        </form>

        <div class="signup-link">
            Don't have an account? <a href="User_signup.jsp">Sign up here</a>
        </div>
    </div>

    <div class="side-section">
        <h2>Delicious Food<br>Awaits</h2>
        <p>Login to explore thousands of restaurants and order your favorite meals.</p>
    </div>
</div>

</body>
</html>
