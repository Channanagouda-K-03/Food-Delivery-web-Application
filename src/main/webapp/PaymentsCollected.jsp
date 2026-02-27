<%@ page import="java.util.List" %>
<%@ page import="com.fdap.model.Payment" %>
<jsp:include page="navBar.jsp" />
<link rel="stylesheet" href="deliveryagent.css" />
<h2>Payments Collected</h2>

<table border="1" cellpadding="8">
    <tr>
        <th>Payment ID</th>
        <th>Order ID</th>
        <th>Amount</th>
        <th>Method</th>
        <th>Status</th>
        <th>Taxation Reference</th>
        <th>Date</th>
    </tr>
    <%
    List<Payment> payments = (List<Payment>) request.getAttribute("payments");
    if (payments != null) {
        for (Payment payment : payments) {
    %>
    <tr>
        <td><%= payment.getPaymentId() %></td>
        <td><%= payment.getOrderId() %></td>
        <td>₹<%= payment.getAmount() %></td>
        <td><%= payment.getPaymentMethod() %></td>
        <td><%= payment.getStatus() %></td>
        <td><%= payment.getTxnReference() %></td>
        <td><%= payment.getCreatedAt() %></td>
    </tr>
    <%
        }
    }
    %>
</table>
