
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Order Status</title>
    <link rel="stylesheet" href="Order.css" />
</head>
<body>
    <div class="container">
        <h2>Order Confirmed!</h2>
        <p>Thank you for your payment. Your order has been successfully placed.</p>

        <%
            String orderId = request.getParameter("orderID");
        %>
        <p>Your Order ID: <strong><%= orderId %></strong></p>

        <div class="actions">
            <a href="trackDelivery?orderId=<%= orderId %>" class="btn">Track Delivery</a>
            <a href="Home.jsp" class="btn">Back to Home</a>
        </div>
    </div>
</body>
</html>
