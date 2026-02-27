package com.fdap.Servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.fdap.Impl.RestaurantinterfaceImpl;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class User_LoginServlet extends HttpServlet {
	
	  protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        String username = request.getParameter("userName"); // note the 'name' in your form is 'userName'
	        String password = request.getParameter("password");

	        try (Connection conn = DB_Connections.getConnection()) {
	            String sql = "SELECT userID, role FROM user WHERE userName=? AND password=?";
	            PreparedStatement ps = conn.prepareStatement(sql);
	            ps.setString(1, username);
	            ps.setString(2, password);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                int userId = rs.getInt("userID"); // fix column name exactly as per your table
	                String role = rs.getString("role");

	                HttpSession session = request.getSession();
	                session.setAttribute("userID", userId);
	                session.setAttribute("userName", username);
	                session.setAttribute("role", role);

	                // redirect based on role
	                switch (role) {
	                    case "Super Admin":
	                        response.sendRedirect("SuperAdmin.jsp");
	                        break;
	                    case "Restaurant Admin":
	                        response.sendRedirect("RestaurantAdmin.jsp");
	                        break;
	                    case "Delivery Agent":
	                        response.sendRedirect("DeliveryAgent.jsp");
	                        break;
	                    case "customer":
	                        response.sendRedirect("Home.jsp");
	                        break;
	                    default:
	                        response.sendRedirect("error.jsp?msg=Unknown+role");
	                        break;
	                }
	            } else {
	                response.sendRedirect("User_login.jsp?error=Invalid+credentials");
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	            response.sendRedirect("error.jsp?msg=Login+failed");
	        }
	    }
	
	
	
	
	
	

//	protected void doPost(HttpServletRequest request, HttpServletResponse response)
//			throws ServletException, IOException {
//
//		String username = request.getParameter("userName");
//		String password = request.getParameter("password");
//
//		try (Connection conn = DB_Connections.getConnection()) {
//			String sql = "SELECT userID, role FROM user WHERE userName=? AND password=?";
//			PreparedStatement ps = conn.prepareStatement(sql);
//			ps.setString(1, username);
//			ps.setString(2, password);
//			ResultSet rs = ps.executeQuery();
//
//			if (rs.next()) {
//				String role = rs.getString("role");
//				int userId = rs.getInt("userID");
//
//				HttpSession session = request.getSession();
//				session.setAttribute("userID", userId);
//				session.setAttribute("userName", username);
//				session.setAttribute("role", role);
//
//				switch (role) {
//				case "Super Admin":
//					response.sendRedirect("SuperAdmin.jsp");
//					break;
//				case "Restaurant Admin":
//				    // fetch from DB
//					RestaurantinterfaceImpl restaurantDao=new RestaurantinterfaceImpl();
//				    int restaurantID = restaurantDao.getRestaurantIdByAdminId(userId);
//				    session.setAttribute("restaurantID", restaurantID);
//				    response.sendRedirect("RestaurantAdmin.jsp");
//				    break;
//
//				case "customer":
//					response.sendRedirect("Home.jsp");
//					break;
//				case "Delivery Agent":
//					session.setAttribute("userID", userId);
//					session.setAttribute("role", role);
//
//					response.sendRedirect("DeliveryAgent.jsp");
//					break;
//				default:
//					response.sendRedirect("error.jsp?msg=Invalid+role");
//				}
//			} else {
//				response.sendRedirect("User_login.jsp?error=Invalid credentials");
//			}
//
//		} catch (SQLException e) {
//			e.printStackTrace();
//			response.sendRedirect("error.jsp?msg=Login+failed");
//		}
//	}
}

//	@Override
//	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//
//		UserinterfaceImpl impl = new UserinterfaceImpl();
//
//		String userName = req.getParameter("userName");
//		String password = req.getParameter("password");
//
//		User user = impl.getUser(userName);
//
//		// resp.setContentType("text/jsp");
//
//		PrintWriter writer = resp.getWriter();
//
//        if (user != null) {
//            HttpSession session = req.getSession();
//            session.setAttribute("userID", user.getUserID()); 
//            session.setAttribute("userName", user.getName()); 
//            resp.sendRedirect("Home.jsp");
//        } else {
//            resp.sendRedirect("User_login.jsp?msg=Invalid+credentials");
//        }
//
//	}
