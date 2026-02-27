<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.fdap.model.OrderedItems" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ordered Items</title>
<link rel="stylesheet" href="Order.css">
</head>
<body>

<h2>Items in Your Order</h2>

<%
    List<OrderedItems> items = (List<OrderedItems>) request.getAttribute("items");
    if (items != null && !items.isEmpty()) {
%>
<table border="1" cellpadding="8" cellspacing="0">
    <tr>
        <th>Item ID</th>
        <th>Menu ID</th>
        <th>Quantity</th>
        <th>Amount (₹)</th>
    </tr>
<%
    for (OrderedItems item : items) {
%>
    <tr>
        <td><%= item.getOrderItemID() %></td>
        <td><%= item.getMenuID() %></td>
        <td><%= item.getQuantity() %></td>
        <td>₹<%= item.getTotalAmount() %></td>
    </tr>
<%
    }
%>
</table>
<%
    } else {
%>
    <p>No items found for this order.</p>
<%
    }
%>

<br>
<a href="Orders.jsp">← Back to Orders</a>

</body>
</html>
