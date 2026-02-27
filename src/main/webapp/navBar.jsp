<%
String role = (String) session.getAttribute("role");
%>
<nav>
    <ul>
        <li><a href="index.html">Home</a></li>
        <% if ("Super Admin".equals(role)) { %>
            <li><a href="manageUsers.jsp">Manage Users</a></li>
            <li><a href="manageRestaurants.jsp">Manage Restaurants</a></li>
            <li><a href="allOrders.jsp">All Orders</a></li>
            <li><a href="salesReport.jsp">Sales Report</a></li>
        <% } else if ("Restaurant Admin".equals(role)) { %>
            <li><a href="RestaurantAdmin.jsp">Dashboard</a></li>
            <li><a href="addMenu.jsp">Add Menu</a></li>
            <li><a href="addOffer.jsp">Add Offer</a></li>
            <li><a href="viewOffers.jsp">View Offers</a></li>
        <% } else if ("Delivery Agent".equals(role)) { %>
            <li><a href="assignedOrders.jsp">Assigned Orders</a></li>
            <li><a href="PaymentsCollected.jsp">Payments Collected</a></li>
        <% } else if ("customer".equals(role)) { %>
            <li><a href="Home.jsp">Browse Restaurants</a></li>
            <li><a href="MyOrders.jsp">My Orders</a></li>
        <% } %>
        <li><a href="logout">Logout</a></li>
    </ul>
</nav>
