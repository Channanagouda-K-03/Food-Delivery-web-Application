<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.fdap.model.Menu" %>

<!DOCTYPE html>
<html>
<head>
    <title>Trending Menus</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f9f9f9;
            margin: 0;
            padding: 20px;
        }
        .container {
            max-width: 1100px;
            margin: auto;
        }
        h2 {
            text-align: center;
            margin-bottom: 30px;
            color: #333;
        }
        .cards {
            display: flex;
            flex-wrap: wrap;
            gap: 20px;
            justify-content: center;
        }
        .card {
            background: #fff;
            width: 250px;
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
            transition: transform 0.2s;
        }
        .card:hover {
            transform: translateY(-5px);
        }
        .card img {
            width: 100%;
            height: 160px;
            object-fit: cover;
        }
        .card-content {
            padding: 15px;
        }
        .card-content h3 {
            margin: 0 0 10px;
            font-size: 18px;
            color: #444;
        }
        .card-content p {
            font-size: 14px;
            color: #666;
            margin: 0 0 8px;
        }
        .price {
            font-weight: bold;
            color: #28a745;
        }
        
    </style>
</head>
<body>
<div class="container">
    <h2>🔥 Trending Menus</h2>
    <div class="cards">
        <%
            List<Menu> trendingMenus = (List<Menu>) request.getAttribute("trendingMenus");
            if (trendingMenus != null && !trendingMenus.isEmpty()) {
                for (Menu menu : trendingMenus) {
        %>
            <div class="card">
                <img src="<%= menu.getImagePath() %>" alt="<%= menu.getItemName() %>">
                <div class="card-content">
                    <h3><%= menu.getItemName() %></h3>
                    <p><%= menu.getDescription() %></p>
                    <p class="price">₹<%= menu.getPrice() %></p>
                    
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
            <p style="text-align:center; color:#888;">No trending menus at the moment.</p>
        <%
            }
        %>
    </div>
</div>
</body>
</html>
