<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.fdap.model.Menu" %>

<!DOCTYPE html>
<html>
<head>
    <title>Top Picks</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #fafafa;
            padding: 2rem;
        }
        .grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 1.5rem;
        }
        .card {
            background: #fff;
            border-radius: 1rem;
            box-shadow: 0 8px 20px rgba(0,0,0,0.1);
            overflow: hidden;
            transition: transform 0.3s;
        }
        .card:hover {
            transform: translateY(-5px);
        }
        .card img {
            width: 100%;
            height: 150px;
            object-fit: cover;
        }
        .card-content {
            padding: 1rem;
        }
        .item-name {
            font-size: 1.1rem;
            font-weight: bold;
            color: #333;
            margin-bottom: 0.5rem;
        }
        .price {
            color: #007bff;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <h2>Top Picks For You 🔥</h2>
    <div class="grid">
        <%
            List<Menu> topPicks = (List<Menu>) request.getAttribute("topPicks");
            if (topPicks != null && !topPicks.isEmpty()) {
                for (Menu menu : topPicks) {
        %>
            <div class="card">
                <img src="<%= menu.getImagePath() %>" alt="<%= menu.getItemName() %>">
                <div class="card-content">
                    <div class="item-name"><%= menu.getItemName() %></div>
                    <div class="price">₹<%= menu.getPrice() %></div>
                    <div><%= menu.getDescription() %></div>
                    
                    
                               <form action="AddToCartServlet" method="post" style="margin-top: 10px;">
                    <input type="hidden" name="menuID" value="<%=menu.getMenuID()%>">
                    <input type="hidden" name="itemName" value="<%=menu.getItemName()%>">
                    <input type="hidden" name="quantity" value="1">
                    <input type="hidden" name="price" value="<%=menu.getPrice()%>">
                    <input type="hidden" name="restaurantID" value="<%=menu.getRestaurantID()%>">
                    <button type="submit" class="add-to-cart"
                        style="background: #ff6600; border: #ff6600; border-radius:5px;  color: white ; cursor: pointer; text-decoration: none;">
                        Add to Cart
                    </button>
                </form>
               
                <form action="AddToFavoritesServlet" method="post">
    	<input type="hidden" name="menuID" value="<%= menu.getMenuID() %>">
    	<input type="hidden" name="userID" value="<%= session.getAttribute("userID") %>">
    	<button type="submit"  style="background: #ff6600; border: #ff6600;border-radius:5px; color: white ; cursor: pointer; text-decoration: none;">❤️Favorites</button>
		</form>
                    
                </div>
            </div>
        <%
                }
            } else {
        %>
            <p>No top picks found.</p>
        <%
            }
        %>
    </div>
</body>
</html>
