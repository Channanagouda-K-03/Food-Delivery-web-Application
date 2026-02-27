package com.fdap.Servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.fdap.Impl.OrderDeliveryImpl;
import com.fdap.model.OrderDelivery;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/assignedOrders")
public class AssignedOrderServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userID") == null) {
            response.sendRedirect("User_login.jsp?error=Please+login+first");
            return;
        }

        int deliveryAgentId = (Integer) session.getAttribute("userID");

        Connection conn =DB_Connections.getConnection();
        OrderDeliveryImpl dao = new OrderDeliveryImpl(conn);
        List<OrderDelivery> orders=null;
		try {
			orders = dao.getDeliveriesByAgent(deliveryAgentId);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        request.setAttribute("orders", orders);
        request.getRequestDispatcher("assignedOrders.jsp").forward(request, response);
    }
}

