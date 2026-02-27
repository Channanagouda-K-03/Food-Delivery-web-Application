package com.fdap.Servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.fdap.Impl.OrdersinterfaceImpl;
import com.fdap.model.Orders;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/myOrders")
public class MyOrdersServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userID") == null) {
            response.sendRedirect("User_login.jsp?msg=Please+login+first");
            return;
        }
        
        int userID = (int) session.getAttribute("userID");
       
        
        try (Connection conn = DB_Connections.getConnection()) {
            OrdersinterfaceImpl orderDAO = new OrdersinterfaceImpl(conn);

            List<Orders> ordersList = orderDAO.getOrdersByUserId(userID);
            request.setAttribute("orders", ordersList);
            
            
            request.getRequestDispatcher("Orders.jsp").forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?msg=Failed+to+load+orders");
        }
    }
}
