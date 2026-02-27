<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.fdap.model.Restaurant" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Restaurants</title>
<link rel="stylesheet" href="restaurant.css">
</head>
<body>

<h2 class="section-title">Top restaurant chains in Bangalore</h2>

<div class="scroll-container">
    <%
    List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("allRestaurants");
    if (restaurants != null) {
        for (Restaurant restaurant : restaurants) {
    %>
    <a href="Menu?restaurantID=<%=restaurant.getRestID()%>" class="restaurant-link">
        <div class="restaurant-card">
            <div class="image-container">
                <img src="<%=restaurant.getImagePath()%>" alt="Restaurant Image">
                <div class="overlay-text">ITEMS AT ₹<%= Math.max(59, 50 + (int)(Math.random()*100)) %></div>
            </div>
            <div class="details">
                <h3><%=restaurant.getName()%></h3>
                <div class="rating-time">
                    <span>⭐ 4.<%= (int)(Math.random()*5) %> • 30-40 mins</span>
                </div>
                <div class="cuisine"><%=restaurant.getCuisineType()%></div>
                <div class="location"><%=restaurant.getAddress()%></div>
            </div>
        </div>
    </a>
    <%
        }
    } else {
        out.println("No restaurants found.");
    }
    %>
</div>

</body>
</html>
