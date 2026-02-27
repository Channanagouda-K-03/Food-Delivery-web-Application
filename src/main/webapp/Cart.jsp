<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.Map" %>
<%@ page import="com.fdap.model.Cart" %>
<%@ page import="com.fdap.model.CartItem" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>

<link rel="stylesheet" href="cart.css">
</head>
<body>

<%
String message = (String) session.getAttribute("message");
if (message != null) {
%>
    <div class="success-message"><%= message %></div>
<%
    session.removeAttribute("message");
}
%>


<%
Cart cart = (Cart) session.getAttribute("cart");
if (cart != null && !cart.getCartItems().isEmpty()) {
%>
    <h2 style="text-align: center;">Your Cart (Restaurant ID: <%= cart.getRestaurantId() %>)</h2>
    <table>
        <tr>
            <th>Item</th>
            <th>Price (₹)</th>
            <th>Quantity</th>
            <th>Subtotal (₹)</th>
            <th>Actions</th>
        </tr>
    <%
    for (Map.Entry<Integer, CartItem> entry : cart.getCartItems().entrySet()) {
        CartItem item = entry.getValue();
    %>
        <tr>
            <td><%= item.getItemName() %></td>
            <td><%= item.getPrice() %></td>
            <td>
                <form action="UpdateCartServlet" method="post" style="display:inline;">
                    <input type="hidden" name="itemId" value="<%= item.getMenuID() %>">
                    <input type="number" name="quantity" value="<%= item.getQuantity() %>" min="1" style="width: 50px;">
                    <button type="submit" class="btn btn-update">Update</button>
                </form>
            </td>
            <td><%= item.getPrice() * item.getQuantity() %></td>
            <td>
                <form action="DeleteCartItemServlet" method="post" style="display:inline;">
                    <input type="hidden" name="itemId" value="<%= item.getMenuID() %>">
                    <button type="submit" class="btn btn-delete">Delete</button>
                </form>
            </td>
        </tr>
    <%
    }
    %>
    </table>
    <div class="total">Total: ₹<%= cart.getTotalAmount() %></div>

    <!-- Place Order Button -->
    <div style="text-align: center; margin-top: 20px;">
        <form action="placeOrder" method="post">
            <button type="submit" class="btn btn-placeorder">Place Order</button>
        </form>
    </div>
<%
} else {
%>
    <h3>Your cart is empty.</h3>
<%
}
%>

</body>
</html>
