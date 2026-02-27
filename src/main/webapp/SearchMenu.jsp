<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.fdap.model.Menu" %>
<%
    List<Menu> menus = (List<Menu>) request.getAttribute("menus");
    String searchText = (String) request.getAttribute("searchText");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Search Results</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f8f9fa;
            margin: 0;
            padding: 20px;
        }
        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #333;
        }
        .grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 1.5rem;
            max-width: 1200px;
            margin: auto;
        }
        .card {
            background: #fff;
            border-radius: 12px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            overflow: hidden;
            transition: transform 0.3s;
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
            padding: 1rem;
        }
        .card-content h3 {
            margin: 0 0 10px;
            font-size: 1.1rem;
            color: #333;
        }
        .price {
            color: #28a745;
            font-weight: bold;
            margin-top: 5px;
        }
        .desc {
            font-size: 0.9rem;
            color: #666;
        }
    </style>
</head>
<body>

<h2>Search Results for "<%= searchText %>"</h2>

<% if (menus != null && !menus.isEmpty()) { %>
    <div class="grid">
    <% for (Menu menu : menus) { %>
        <div class="card">
            <img src="<%= menu.getImagePath() %>" alt="<%= menu.getItemName() %>">
            <div class="card-content">
                <h3><%= menu.getItemName() %></h3>
                <div class="desc"><%= menu.getDescription() %></div>
                <div class="price">₹<%= menu.getPrice() %></div>
                
                                <form action="AddToCartServlet" method="post" style="margin-top: 10px;">
                    <input type="hidden" name="menuID" value="<%=menu.getMenuID()%>">
                    <input type="hidden" name="itemName" value="<%=menu.getItemName()%>">
                    <input type="hidden" name="quantity" value="1">
                    <input type="hidden" name="price" value="<%=menu.getPrice()%>">
                    <input type="hidden" name="restaurantID" value="<%=menu.getRestaurantID()%>">
                    <button type="submit" class="add-to-cart"
                        style="background: #ff6600; border: #ff6600;border-radius:5px; color: white ; cursor: pointer; text-decoration: none;">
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
    <% } %>
    </div>
<% } else { %>
    <p style="text-align:center; color:#888; margin-top:50px;">
        No menus found for "<%= searchText %>". Try another search.
    </p>
<% } %>

</body>
</html>
