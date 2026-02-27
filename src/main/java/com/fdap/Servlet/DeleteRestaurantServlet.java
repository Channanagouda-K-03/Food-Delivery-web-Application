package com.fdap.Servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.fdap.Impl.RestaurantinterfaceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteRestaurant")
public class DeleteRestaurantServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String restaurantIdStr = request.getParameter("restaurantID");
        if (restaurantIdStr != null) {
            int restaurantID = Integer.parseInt(restaurantIdStr);

            RestaurantinterfaceImpl dao = new RestaurantinterfaceImpl();
            try {
                dao.deleteRestaurant(restaurantID);
                response.sendRedirect("viewRestaurants");
            } catch (SQLException e) {
                e.printStackTrace();
                response.sendRedirect("error.jsp?msg=Failed+to+delete+restaurant");
            }
        }
    }
}
