<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <title>Restaurant Admin Dashboard</title>
    <link rel="stylesheet" href="resadmin.css" />
</head>
<body>
    <div class="container">
        <h1>Welcome Restaurant Admin</h1>
        <div class="card">
            <h2>Manage Restaurants</h2>
            <a href="addRestaurant.jsp" class="btn">Add New Restaurant</a>
            <a href="Search.jsp" class="btn">View All Restaurants</a>
        </div>
        <div class="card">
            <h2>Manage Menus</h2>
            <a href="addMenu.jsp" class="btn">Add Menu Item</a>
            <a href="viewMenus.jsp" class="btn">View/Edit Menu</a>
        </div>
        <div class="card">
            <h2>Offers</h2>
            <a href="addOffer.jsp" class="btn">Create Offer</a>
            <a href="viewOffers.jsp" class="btn">View Offers</a>
        </div>
    </div>
</body>
</html>
