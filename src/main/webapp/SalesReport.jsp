<%@ page import="java.util.List" %>
<%@ page import="com.fdap.model.SalesRecord" %>
<jsp:include page="navBar.jsp" />

<h2>Sales Report</h2>

<table border="1" cellpadding="8">
    <tr>
        <th>Restaurant</th>
        <th>Total Orders</th>
        <th>Total Sales (₹)</th>
    </tr>
    <%
    List<SalesRecord> sales = (List<SalesRecord>) request.getAttribute("sales");
    if (sales != null) {
        for (SalesRecord record : sales) {
    %>
    <tr>
        <td><%= record.getRestaurantName() %></td>
        <td><%= record.getTotalOrders() %></td>
        <td>₹<%= record.getTotalSales() %></td>
    </tr>
    <%
        }
    }
    %>
</table>
