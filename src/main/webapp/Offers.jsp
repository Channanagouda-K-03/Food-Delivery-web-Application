<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.fdap.model.Offer" %>

<!DOCTYPE html>
<html>
<head>
    <title>Available Offers</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f1f8ff;
            padding: 2rem;
        }
        .offers-container {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 1.5rem;
        }
        .offer-card {
            background: #fff;
            border-radius: 1rem;
            padding: 1.5rem;
            box-shadow: 0 8px 20px rgba(0,0,0,0.1);
            transition: transform 0.3s;
        }
        .offer-card:hover {
            transform: translateY(-5px);
        }
        .offer-code {
            font-size: 1.2rem;
            font-weight: bold;
            color: #007bff;
            margin-bottom: 0.5rem;
        }
        .offer-description {
            margin-bottom: 1rem;
            color: #555;
        }
        .offer-extra {
            font-size: 0.9rem;
            color: #888;
        }
    </style>
</head>
<body>
    <h2>Available Offers For You</h2>
    <div class="offers-container">
        <%
            List<Offer> offers = (List<Offer>) request.getAttribute("offers");
            if (offers != null && !offers.isEmpty()) {
                for (Offer offer : offers) {
        %>
            <div class="offer-card">
                <div class="offer-code"><%= offer.getCode() %></div>
                <div class="offer-description"><%= offer.getDescription() %></div>
                <div class="offer-extra">
                    <%= offer.getDiscountPercent() %>% OFF up to ₹<%= offer.getMaxDiscount() %><br/>
                    On orders above ₹<%= offer.getMinOrderValue() %>
                </div>
            </div>
        <%
                }
            } else {
        %>
            <p style="text-align:center; color:#777;">No offers available at this moment.</p>
        <%
            }
        %>
    </div>
</body>
</html>
