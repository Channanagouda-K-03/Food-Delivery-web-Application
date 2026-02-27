<%@ page import="java.util.List" %>
<%@ page import="com.fdap.model.Offer" %>
<jsp:include page="navBar.jsp" />

<h2>My Offers</h2>

<table border="1" cellpadding="8">
    <tr>
        <th>Title</th>
        <th>Description</th>
        <th>Discount (%)</th>
        <th>Valid Until</th>
    </tr>
    <%
    List<Offer> offers = (List<Offer>) request.getAttribute("offers");
    if (offers != null) {
        for (Offer offer : offers) {
    %>
    <tr>
        <td><%= offer.getTitle() %></td>
        <td><%= offer.getDescription() %></td>
        <td><%= offer.getDiscountPercent() %></td>
        <td><%= offer.getValidUntil() %></td>
    </tr>
    <%
        }
    }
    %>
</table>
