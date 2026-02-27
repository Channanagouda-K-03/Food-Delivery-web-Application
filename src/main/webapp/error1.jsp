<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error - Food Delivery App</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #fffdf8;
            color: #333;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }
        .error-container {
            text-align: center;
            background: #fff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 6px 20px rgba(0,0,0,0.1);
            max-width: 500px;
        }
        .error-container h1 {
            font-size: 2.2rem;
            margin-bottom: 15px;
            color: #fc8019; /* Swiggy orange */
        }
        .error-container p {
            font-size: 1.1rem;
            margin-bottom: 25px;
            color: #555;
        }
        .error-container a {
            display: inline-block;
            padding: 12px 25px;
            background: #fc8019;
            color: #fff;
            text-decoration: none;
            border-radius: 30px;
            font-size: 1rem;
            transition: background 0.3s;
        }
        .error-container a:hover {
            background: #e6730f;
        }
    </style>
</head>
<body>

<div class="error-container">
    <h1>Oops! Something went wrong.</h1>
    <p>
        <% 
            String errorMsg = request.getParameter("msg");
            if (errorMsg == null || errorMsg.trim().isEmpty()) {
                errorMsg = "An unexpected error occurred. Please try again later.";
            }
        %>
        <%= errorMsg %>
    </p>
    <a href="User_login.jsp">Back to Home</a>
</div>

</body>
</html>
