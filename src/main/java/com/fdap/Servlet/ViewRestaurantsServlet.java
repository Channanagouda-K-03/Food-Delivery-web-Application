package com.fdap.Servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.fdap.Impl.RestaurantinterfaceImpl;
import com.fdap.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewRestaurants")
public class ViewRestaurantsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");

        RestaurantinterfaceImpl restaurantDao = new RestaurantinterfaceImpl();
        List<Restaurant> restaurants = null;

        try {
            if ((name != null && !name.isEmpty())) {
               
                restaurants = restaurantDao.searchRestaurants(name);
            } else {
                restaurants = restaurantDao.getAllRestaurants();
            }
            request.setAttribute("restaurants", restaurants);
            request.getRequestDispatcher("viewRestaurants.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?msg=Failed+to+load+restaurants");
        }
    }
}
