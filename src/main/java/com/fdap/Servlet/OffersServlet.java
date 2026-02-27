package com.fdap.Servlet;

import com.fdap.Impl.OffersImpl;
import com.fdap.model.Offer;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.util.List;

@WebServlet("/offers")
public class OffersServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        BigDecimal cartTotal = BigDecimal.ZERO;
        String cartTotalStr = request.getParameter("cartTotal");
        if (cartTotalStr != null && !cartTotalStr.isEmpty()) {
            cartTotal = new BigDecimal(cartTotalStr);
        }

        try (Connection conn = DB_Connections.getConnection()) {
        	OffersImpl offerDAO = new OffersImpl(conn);
            List<Offer> offers = offerDAO.getActiveOffers();

            request.setAttribute("offers", offers);
            request.getRequestDispatcher("Offers.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?msg=Could+not+fetch+offers");
        }
    }
}
