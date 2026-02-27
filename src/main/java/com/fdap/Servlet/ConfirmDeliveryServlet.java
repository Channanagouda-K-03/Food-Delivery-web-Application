package com.fdap.Servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import com.fdap.Impl.OrderDeliveryImpl;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/confirmDelivery")
public class ConfirmDeliveryServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userID") == null) {
            response.sendRedirect("User_login.jsp?error=Please+login+first");
            return;
        }

        int deliveryAgentId = (Integer) session.getAttribute("userID");
        
        int orderId = Integer.parseInt(request.getParameter("order_id"));
        Connection conn =DB_Connections.getConnection();
        OrderDeliveryImpl dao = new OrderDeliveryImpl(conn);
        try {
            dao.confirmDelivery(orderId, deliveryAgentId);
            response.sendRedirect("ConfirmDelivery.jsp");
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?msg=Delivery+confirmation+failed");
        }
    }
}

