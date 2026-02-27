<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.fdap.model.Restaurant" %>
<%
    List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("restaurants");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Restaurants</title>
    <link rel="stylesheet" href="../css/admin.css" />
</head>
<body>
<div class="container">
    <h1>All Restaurants</h1>
    <table border="1" cellpadding="10">
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Address</th>
            <th>Contact</th>
        </tr>
        <% if (restaurants != null) {
            for (Restaurant r : restaurants) { %>
            <tr>
                <td><%= r.getRestID() %></td>
                <td><%= r.getName() %></td>
                <td><%= r.getAddress() %></td>
                <td><%= r.getPhoneNumber() %></td>
            </tr>
        <% }} %>
    </table>
</div>

<% String role = (String) session.getAttribute("role"); %>
<% for (Restaurant r : restaurants) { %>
    <div class="card">
        <h3><%= r.getName() %></h3>
        <p><strong>Address:</strong> <%= r.getAddress() %></p>
        <p><strong>Contact:</strong> <%= r.getPhoneNumber() %></p>
        <% if ("Super Admin".equalsIgnoreCase(role)) { %>
            <form action="deleteRestaurant" method="post" style="margin-top:10px;">
                <input type="hidden" name="restaurantID" value="<%= r.getRestID() %>">
                <button type="submit" style="background:red;color:white;border:none;padding:5px 10px;border-radius:5px;">Delete</button>
            </form>
        <% } %>
    </div>
<% } %>

</body>
</html>
