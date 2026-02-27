package com.fdap.Servlet;

import java.io.IOException;
import java.util.List;

import com.fdap.Impl.OffersImpl;
import com.fdap.model.Offer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/viewOffers")
public class ViewOffersServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userID") == null) {
            response.sendRedirect("User_login.jsp?error=Please+login+first");
            return;
        }

        int restaurantAdminId = (Integer) session.getAttribute("userID");

        OffersImpl dao = new OffersImpl();
        List<Offer> offers = dao.getOffersByRestaurantAdmin(restaurantAdminId);

        request.setAttribute("offers", offers);
        request.getRequestDispatcher("viewOffers.jsp").forward(request, response);
    }
}

