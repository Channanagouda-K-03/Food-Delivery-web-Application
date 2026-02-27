
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.fdap.model.Delivery" %>
<%
    Delivery delivery = (Delivery) request.getAttribute("delivery");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Delivery Status</title>
    <link rel="stylesheet" href="Order.css" />
</head>
<body>
    <div class="container">
        <h2>Delivery Status</h2>

        <% if (delivery != null) { %>
            <p>Status: <strong><%= delivery.getDeliveryStatus() %></strong></p>
            <p>Estimated Time: <strong><%= delivery.getEta() %></strong></p>
            <p>Delivery update: <strong><%= delivery.getUpdatedAt() %></strong></p>
            <p>Location: <strong><%= delivery.getCurrentLocation() %></strong></p>
        <% } else { %>
            <p>Delivery details not found. Please try again later.</p>
        <% } %>

        <div class="actions">
            <a href="home.jsp" class="btn">Back to Home</a>
        </div>
    </div>
</body>
</html>

