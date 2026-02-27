<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sign Up | FoodieExpress</title>

<link rel="stylesheet" href="Signup.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

</head>
<body>

<div class="signup-container">
    <div class="form-section">
        <h1>FoodieExpress</h1>
        <p>Create your account and start ordering delicious food!</p>
        
        <form action="User_SignupServlet" method="post">
            <div class="input-group">
                <i class="fas fa-user"></i>
                <input type="text" placeholder="First Name" name="name" required>
            </div>
            <div class="input-group">
                <i class="fas fa-user"></i>
                <input type="text" placeholder="User Name" name="userName" required>
            </div>
          
            <div class="input-group">
                <i class="fas fa-envelope"></i>
                <input type="email" placeholder="Email" name="email" required>
                <div id="emailError" class="error"></div>
            </div>
            <div class="input-group">
                <i class="fas fa-lock"></i>
                <input type="password" placeholder="Password" name="password" required>
                <div id="passwordError" class="error"></div>
            </div>
            <div class="input-group">
                <i class="fas fa-lock"></i>
                <input type="password" placeholder="Re-enter Password" name="password" required>
                <div id="passwordError" class="error"></div>
            </div>
            <div class="input-group">
                <i class="fas fa-phone"></i>
                <input type="text" placeholder="Phone Number" name="phoneNumber" required>
            </div>
            <div class="input-group">
                <i class="fas fa-map-marker-alt"></i>
                <input type="text" placeholder="Address" name="address">
            </div>
            <div class="input-group">
                <select name="role" required>
                    <option value="">Select Role</option>
                    <option value="customer">Customer</option>
                    <option value="Restaurant Admin">Restaurant Admin</option>
                    <option value="Super Admin">Super Admin</option>
                    <option value="Delivery Agent">Delivery Agent</option>
                    
                </select>
            </div>
            <button type="submit" class="signup-btn">Sign Up</button>
            <div class="login-link">
                Already have an account? <a href="User_login.jsp">Login</a>
            </div>
        </form>
    </div>
    <div class="side-section">
        <h2>Join the Food<br>Revolution</h2>
    </div>
</div>


<script>
function validateForm() {
    let email = document.getElementById("email").value.trim();
    let password = document.getElementById("password").value.trim();
    let valid = true;

    // Reset errors
    document.getElementById("emailError").innerText = "";
    document.getElementById("passwordError").innerText = "";

    // Validate email using regex
    let emailRegex = /^[^@\s]+@[^@\s]+\.[^@\s]+$/;
    if (!emailRegex.test(email)) {
        document.getElementById("emailError").innerText = "Please enter a valid email.";
        valid = false;
    }

    // Validate password: at least 8 chars, one uppercase, one lowercase, one digit, one special char
    let passwordRegex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[\W_]).{8,}$/;
    if (!passwordRegex.test(password)) {
        document.getElementById("passwordError").innerText = 
            "Password must be at least 8 characters long, with uppercase, lowercase, number & special char.";
        valid = false;
    }

    return valid; // if false, form does NOT submit
}
</script>


</body>
</html>
