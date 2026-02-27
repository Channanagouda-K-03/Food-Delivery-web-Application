<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String txnRef = (String) request.getAttribute("txnRef");
    int orderID = (Integer) request.getAttribute("orderID");
%>
<!DOCTYPE html>
<html>
<head>
    <title>UPI Payment</title>
</head>
<body>
    <h2>UPI Payment Gateway</h2>
    <p>Txn Reference: <%= txnRef %></p>
    <p>Scan QR or pay via GPay/PhonePe...</p>
    <form action="completePayment" method="post">
        <input type="hidden" name="orderID" value="<%= orderID %>">
        <input type="hidden" name="txnRef" value="<%= txnRef %>">
        <input type="hidden" name="paymentMethod" value="UPI">
        <button type="submit">Simulate Payment Success</button>
    </form>
</body>
</html>
