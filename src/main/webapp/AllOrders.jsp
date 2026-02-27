<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.fdap.model.Orders,com.fdap.model.User" %>
<%
    List<Orders> orders = (List<Orders>) request.getAttribute("orders");
	User user=new User();
%>
<!DOCTYPE html>
<html>
<head>
    <title>All Orders</title>
    <link rel="stylesheet" href="../css/admin.css" />
</head>
<body>
<div class="container">
    <h1>All Orders</h1>
    <table border="1" cellpadding="10">
        <tr>
            <th>Order ID</th>
            <th>User</th>
            <th>Amount</th>
            <th>Status</th>
            <th>Payment</th>
        </tr>
        <% if (orders != null) {
            for (Orders o : orders) { %>
            <tr>
                <td><%= o.getOrderID() %></td>
                <td><%= user.getName() %></td>
                <td>₹<%= o.getTotalAmount() %></td>
                <td><%= o.getStatus() %></td>
                <td><%= o.getPaymentStatus() %></td>
            </tr>
        <% }} %>
    </table>
</div>
</body>
</html>
