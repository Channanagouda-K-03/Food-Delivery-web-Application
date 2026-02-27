<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <title>Super Admin Dashboard</title>
    <link rel="stylesheet" href="../css/admin.css" />
</head>
<body>
    <div class="container">
        <h1>Welcome Super Admin</h1>
        <div class="card">
            <h2>User Management</h2>
            <a href="manageUsers" class="btn">Manage Users</a>
        </div>
        <div class="card">
            <h2>Restaurants</h2>
            <a href="manageRestaurants" class="btn">View/Edit Restaurants</a>
        </div>
        <div class="card">
            <h2>Orders</h2>
            <a href="allOrders" class="btn">View All Orders</a>
        </div>
        <div class="card">
            <h2>Reports</h2>
            <a href="salesReport" class="btn">Sales Reports</a>
        </div>
    </div>
</body>
</html>
