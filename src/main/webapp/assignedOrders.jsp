<%@ page import="java.util.List" %>
<%@ page import="com.fdap.model.OrderDelivery" %>
<jsp:include page="navBar.jsp" />

<link rel="stylesheet" href="deliveryagent.css" />

<h2>Assigned Orders</h2>
<table border="1">
    <tr>
        <th>Order ID</th>
        <th>Address</th>
        <th>Status</th>
        <th>Total</th>
        <th>Action</th>
    </tr>
    <%
    List<OrderDelivery> orders = (List<OrderDelivery>) request.getAttribute("orders");
    if (orders != null) {
        for (OrderDelivery order : orders) {
    %>
    <tr>
        <td><%= order.getOrder_id() %></td>
        <td><%= order.getDeliveryAddress() %></td>
        <td><%= order.getDelivery_status() %></td>
        <td><%= order.getTotalAmount() %></td>
        <td><%= order.getCustomerID() %>
        <td>
            <% if (!"DELIVERED".equals(order.getDelivery_status())) { %>
            <a href="ConfirmDelivery.jsp?order_id=<%= order.getOrder_id() %> ">Confirm</a>
            
            <% } else { %>
            Delivered
            <% } %>
        </td>
    </tr>
    <%
        }
    }
    %>
</table>
