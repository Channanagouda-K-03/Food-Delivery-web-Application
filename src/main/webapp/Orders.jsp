<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.fdap.model.Orders" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Orders</title>
<link rel="stylesheet" href="Order.css">
</head>
<body>

<h2>Your Orders</h2>

<%
    List<Orders> orders = (List<Orders>) request.getAttribute("orders");
    if (orders != null && !orders.isEmpty()) {
%>
<table border="1" cellpadding="8" cellspacing="0">
    <tr>
        <th>Order ID</th>
        <th>Total Amount (₹)</th>
        <th>Status</th>
        <th>Payment Status</th>
        <th>Actions</th>
    </tr>
<%
    for (Orders order : orders) {
%>
    <tr>
        <td><%= order.getOrderID() %></td>
        <td>₹<%= order.getTotalAmount() %></td>
        <td><%= order.getStatus() %></td>
        <td><%= order.getPaymentStatus() %></td>
        <td>
            <a href="orderItems?orderId=<%= order.getOrderID() %>">View Items</a>
            
            
        </td>
    </tr>
<%
    }
%>
</table>
<%
    } else {
%>
    <p>No orders found.</p>
<%
    }
%>

</body>
</html>
