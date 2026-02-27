package com.fdap.Servlet;

import com.fdap.Impl.RestaurantinterfaceImpl;
import com.fdap.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/manageRestaurants")
public class ManageRestaurantServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RestaurantinterfaceImpl restaurantDao = new RestaurantinterfaceImpl();
        List<Restaurant> restaurants = restaurantDao.getAllRestaurants();
		request.setAttribute("restaurants", restaurants);
		request.getRequestDispatcher("ManageRestaurants.jsp").forward(request, response);
    }
}
