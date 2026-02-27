<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.fdap.model.Restaurant" %>
<%
    List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("restaurants");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Restaurants | FoodieExpress</title>
    <link rel="stylesheet" href="viewRestaurants.css">
</head>
<body>

<div class="container">
    <h2>All Restaurants</h2>

    <% if (restaurants != null && !restaurants.isEmpty()) { %>
    <div class="grid">
        <% for (Restaurant r : restaurants) { %>
        <div class="card">
            <h3><%= r.getName() %></h3>
            <p><strong>Address:</strong> <%= r.getAddress() %></p>
            <p><strong>Contact:</strong> <%= r.getPhoneNumber() %></p>
        </div>
        <% } %>
    </div>
    <% } else { %>
    <p>No restaurants found.</p>
    <% } %>
</div>

</body>
</html>

