
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@page import="java.util.List,com.fdap.model.OrderedItems" %>
<!DOCTYPE html>
<html>
<head>
    <title>Order Summary</title>
    <link rel="stylesheet" href="css/style.css" />
</head>
<body>
    <div class="container">
        <h2>Your Order Summary</h2>
        <table>
            <tr>
                <th>Item</th>
                <th>Quantity</th>
                <th>Price</th>
            </tr>
            <% 
                List<OrderedItems> orderedItems = (List<OrderedItems>) request.getAttribute("orderedItems");
                if(orderedItems != null){
                    for(OrderedItems item : orderedItems){
            %>
            <tr>
                <td><%= item.getOrderItemID() %></td>
                <td><%= item.getQuantity() %></td>
                <td>₹<%= item.getTotalAmount() %></td>
            </tr>
            <% 
                    }
                }
            %>
        </table>
        <div class="actions">
            <a href="payment" class="btn">Proceed to Payment</a>
        </div>
    </div>
</body>
</html>
