<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.fdap.model.Menu"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Menu details</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/Menu.css">


</head>
<body>

<%
List<Menu> menus = (List<Menu>) request.getAttribute("allMenus");
if (menus != null && !menus.isEmpty()) {
    for (Menu menu : menus) {
%>
    <div class="menu-container">
        <div class="menu-item">
            <img alt="Menu Image" src="<%=menu.getImagePath()%>" class="menu-image">
            <div class="menu-details">
                <div class="menu-title"><%=menu.getItemName()%></div>
                <div class="menu-description"><%=menu.getDescription()%></div>
                <div class="menu-meta">
                    <span> &#8377;<%=menu.getPrice()%></span> 
                    <span> &#9733;<%=menu.getRatings()%></span>
                    <span> &#9201;20-30 Minutes</span>
                </div>

                <!-- Form to add this menu item to cart -->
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
    </div>
<%
    }
} else {
%>
    <p>No menu items found for this restaurant.</p>
<%
}
%>

</body>
</html>
