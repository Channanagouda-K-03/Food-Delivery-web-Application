<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page session="true" %>
<%@page import="com.fdap.model.Orders" %>
<!DOCTYPE html>
<html>
<head>
    <title>Delivery Dashboard</title>
    <link rel="stylesheet" href="deliveryagent.css" />
</head>
<body>
<% Orders order=new Orders(); %>
    <div class="container">
        <h1>Welcome Delivery Partner</h1>
        <div class="card">
            <h2>Assigned Orders</h2>
            <a href="assignedOrders" class="btn">View Orders</a>
        </div>
        <div class="card">
            <h2>Confirm Deliveries</h2>
            <a href="confirmDelivery?orderID=<%= order.getOrderID()%>" class="btn">Confirm Delivery</a>

        </div>
        <div class="card">
            <h2>Payments</h2>
            <a href="paymentsCollected" class="btn">View Collected Payments</a>
        </div>
    </div>
</body>
</html>
