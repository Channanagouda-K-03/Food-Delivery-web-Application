package com.fdap.Servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.fdap.Impl.UserinterfaceImpl;
import com.fdap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class User_SignupServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		 User user = new User();
	        user.setName(req.getParameter("name"));
	        user.setUserName(req.getParameter("userName"));
	        user.setPassword(req.getParameter("password"));
	        user.setEmail(req.getParameter("email"));
	        user.setPhoneNumber(req.getParameter("phoneNumber"));
	        user.setAddress(req.getParameter("address"));
	        user.setRole(req.getParameter("role"));
	        
	        UserinterfaceImpl userImpl = new UserinterfaceImpl();
	        int res=userImpl.addUser(user);
	        
	        resp.setContentType("text/html");
	        
	        PrintWriter writer = resp.getWriter();
	        
	        if(res==1) {
	        	writer.print("Signup successful");
	        	resp.sendRedirect("User_login.jsp");
	        }else {
	        	writer.print("Signup Unsuccessful");
	        	resp.sendRedirect("User_signup.jsp");
	        }
		
	}
	
	
	
}
