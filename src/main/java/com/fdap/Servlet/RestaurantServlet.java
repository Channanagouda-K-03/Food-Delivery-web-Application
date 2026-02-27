package com.fdap.Servlet;

import java.io.IOException;
import java.util.List;

import com.fdap.Impl.RestaurantinterfaceImpl;
import com.fdap.model.Restaurant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Restaurants")
public class RestaurantServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		RestaurantinterfaceImpl restaurantinterfaceImpl = new RestaurantinterfaceImpl();
		
		List<Restaurant> allRestaurants=restaurantinterfaceImpl.getAllRestaurants();
		
		for (Restaurant restaurant : allRestaurants) {
			System.out.println(restaurant);
		}
		
		req.setAttribute("allRestaurants", allRestaurants);
		resp.setContentType("text/html");
		
		RequestDispatcher requestDispatcher = req.getRequestDispatcher("Restaurants.jsp");
		requestDispatcher.forward(req,resp);
	}
}
