
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Delivery Status</title>
    <link rel="stylesheet" href="Order.css" />
</head>
<body>
    <div class="container">
        <h2>Delivery Status</h2>
        <p>Your order is <strong><%= request.getAttribute("deliveryStatus") %></strong></p>
        <div class="actions">
            <a href="Home.jsp" class="btn">Back to Home</a>
        </div>
    </div>
</body>
</html>
