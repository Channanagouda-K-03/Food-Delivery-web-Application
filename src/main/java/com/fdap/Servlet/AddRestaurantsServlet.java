package com.fdap.Servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.fdap.Impl.RestaurantinterfaceImpl;
import com.fdap.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addRestaurant")
public class AddRestaurantsServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String name = request.getParameter("name");
		String address = request.getParameter("address");
		String contact = request.getParameter("contact");
		String cuisineType = request.getParameter("cuisineType");
		String isActive = request.getParameter("isActive");

		RestaurantinterfaceImpl dao = new RestaurantinterfaceImpl();
		dao.addRestaurant(new Restaurant(name, address, contact, cuisineType, isActive));

		response.setContentType("text/html");
		response.getWriter().println("<script type='text/javascript'>");
		response.getWriter().println("alert('Restaurant added successfully!');");
		response.getWriter().println("location='RestaurantAdmin.jsp';"); // or wherever you want to redirect
		response.getWriter().println("</script>");
		//response.sendRedirect("RestaurantAdmin.jsp");
	}
}
