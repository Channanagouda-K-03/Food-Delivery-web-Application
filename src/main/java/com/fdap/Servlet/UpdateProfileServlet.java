package com.fdap.Servlet;

import java.io.IOException;

import com.fdap.Impl.UserinterfaceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class UpdateProfileServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession();
	    Integer userID = (Integer) session.getAttribute("userID");

	    if (userID == null) {
	        response.sendRedirect("User_login.jsp?msg=Please+login+to+update+profile");
	        return;
	    }

	    String name = request.getParameter("name");
	    String email = request.getParameter("email");
	    String phone = request.getParameter("phone");
	    String address = request.getParameter("address");
	    String location = request.getParameter("location");

	    UserinterfaceImpl userDAO = new UserinterfaceImpl();
	    userDAO.updateProfile(userID, name, email, phone, address, location);

	    response.sendRedirect("ProfileUpdated.jsp");
	}


}
