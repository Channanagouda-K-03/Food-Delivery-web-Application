package com.fdap.Servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.fdap.Impl.OffersImpl;
import com.fdap.model.Offer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addOffer")
public class AddOfferServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userID") == null) {
            response.sendRedirect("User_login.jsp?error=Please+login+first");
            return;
        }

        int restaurantAdminId = (Integer) session.getAttribute("userID");

        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String discount = request.getParameter("discountPercent");
        if(discount != null) {
        	int discountPercent=Integer.parseInt(discount);
        
        String validUntil = request.getParameter("validUntil");

        Offer offer = new Offer();
        offer.setTitle(title);
        offer.setDescription(description);
        offer.setDiscountPercent(discountPercent);
        offer.setValidUntil(validUntil);
        offer.setRestaurantId(restaurantAdminId);

        OffersImpl dao = new OffersImpl();
        try {
            dao.addOffer(offer);
            response.sendRedirect("viewOffers");
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?msg=Failed+to+create+offer");
        }
    }
}

}
