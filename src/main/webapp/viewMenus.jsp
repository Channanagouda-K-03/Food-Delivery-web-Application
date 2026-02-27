<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.fdap.model.Menu" %>
<%@ page session="true" %>
<%
    List<Menu> menus = (List<Menu>) request.getAttribute("menus");
%>
<!DOCTYPE html>
<html>
<head>
    <title>View Menus</title>
    <link rel="stylesheet" href="Order.css" />
</head>
<body>
<div class="container">
    <h1>Your Menu Items</h1>
    <table border="1" cellpadding="10" cellspacing="0">
        <tr>
            <th>Item Name</th>
            <th>Description</th>
            <th>Price</th>
            <th>Actions</th>
        </tr>
        <% if (menus != null) {
            for (Menu menu : menus) { %>
            <tr>
                <td><%= menu.getItemName() %></td>
                <td><%= menu.getDescription() %></td>
                <td>₹<%= menu.getPrice() %></td>
                <td>
                    <a href="editMenu.jsp?id=<%= menu.getMenuID() %>">Edit</a> |
                    <a href="deleteMenu?id=<%= menu.getMenuID() %>">Delete</a>
                </td>
            </tr>
        <% }} %>
    </table>
</div>
</body>
</html>
