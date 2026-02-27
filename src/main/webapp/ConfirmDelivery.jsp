<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="com.fdap.model.Orders,com.fdap.model.OrderDelivery"%>
<%
String orderIdParam = request.getParameter("order_id");
int orderId = 0;
if (orderIdParam != null && !orderIdParam.isEmpty()) {
	orderId = Integer.parseInt(orderIdParam);
}
%>
<!DOCTYPE html>
<html>
<head>
<title>Confirm Delivery</title>
<link rel="stylesheet" href="deliveryagent.css" />
</head>
<body>
	<div class="container">
		<h1>Confirm Delivery</h1>
		<p>
			<strong>Order ID:</strong> ${orderId}
		</p>
		<h2>Delivery Confirmed</h2>


		
	</div>
</body>
</html>
