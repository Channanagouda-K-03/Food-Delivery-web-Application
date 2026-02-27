package com.fdap.Servlet;



import com.fdap.Impl.OrdersinterfaceImpl;
import com.fdap.model.Orders;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/allOrders")
public class AllOrdersServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	 Connection conn=DB_Connections.getConnection();
        OrdersinterfaceImpl ordersDao = new OrdersinterfaceImpl(conn);
        List<Orders> orders = ordersDao.getAllOrders();
		request.setAttribute("orders", orders);
		request.getRequestDispatcher("AllOrders.jsp").forward(request, response);
    }
}
