<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.fdap.model.Menu" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Favorites</title>
    <style>
        .menu-card {
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 16px;
            margin: 10px;
            display: inline-block;
            width: 200px;
            text-align: center;
        }
        img { width: 100%; height: 120px; object-fit: cover; }
    </style>
</head>
<body>
    <h2>My Favorites</h2>

    <%
        List<Menu> favorites = (List<Menu>) request.getAttribute("favorites");
        if (favorites == null || favorites.isEmpty()) {
    %>
        <p>You haven't added any favorites yet.</p>
    <%
        } else {
            for (Menu menu : favorites) {
    %>
        <div class="menu-card">
            <img src="<%= request.getContextPath() %>/images/<%= menu.getImagePath() %>" alt="<%= menu.getItemName() %>">
            <h4><%= menu.getItemName() %></h4>
            <p><%= menu.getDescription() %></p>
            <p>₹<%= menu.getPrice() %></p>
        </div>
    <%
            }
        }
    %>
</body>
</html>
