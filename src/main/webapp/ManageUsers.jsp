<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.fdap.model.User" %>
<%
    List<User> users = (List<User>) request.getAttribute("users");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Users</title>
    <link rel="stylesheet" href="super.css" />
</head>
<body>
<div class="container">
    <h1>All Users</h1>
    <table border="1" cellpadding="10">
        <tr>
            <th>User ID</th>
            <th>Username</th>
            <th>Role</th>
            <th>Status</th>
        </tr>
        <% if (users != null) {
            for (User user : users) { %>
            <tr>
                <td><%= user.getUserID() %></td>
                <td><%= user.getName() %></td>
                <td><%= user.getRole() %></td>
                <td><%= user.getAddress() %></td>
            </tr>
        <% }} %>
    </table>
</div>
</body>
</html>
