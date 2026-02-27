<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@page import="com.fdap.model.Orders"%>
<!DOCTYPE html>
<html>
<head>
    <title>Payment</title>
    <link rel="stylesheet" href="payment.css" />
    <!-- FontAwesome for icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
    <div class="container">
        <h2>Choose Payment Method</h2>

        <%
        Integer orderIDObj = (Integer) session.getAttribute("orderID");
        int orderID = (orderIDObj != null) ? orderIDObj : -1;
        %>

        <form action="payOrder" method="post">
            <input type="hidden" name="orderID" value="<%= orderID %>">

            <label>
                <input type="radio" name="paymentMethod" value="UPI" required>
                <i class="fa-solid fa-mobile-screen-button"></i> UPI
            </label><br>

            <label>
                <input type="radio" name="paymentMethod" value="Card" required>
                <i class="fa-solid fa-credit-card"></i> Credit/Debit Card
            </label><br>

            <label>
                <input type="radio" name="paymentMethod" value="COD" required>
                <i class="fa-solid fa-money-bill-wave"></i> Cash on Delivery
            </label><br>

            <button type="submit" class="btn">Pay Now</button>
        </form>
        
    </div>
</body>
</html>
