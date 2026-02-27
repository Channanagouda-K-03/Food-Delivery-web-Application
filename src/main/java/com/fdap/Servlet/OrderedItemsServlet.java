package com.fdap.Servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.fdap.Impl.OrderedItemsinterfaceImpl;
import com.fdap.model.OrderedItems;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/orderItems")
public class OrderedItemsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	String orderIDStr = request.getParameter("orderId");
    	System.out.println("DEBUG: orderIDStr = " + orderIDStr);

    	if (orderIDStr == null || orderIDStr.isEmpty()) {
    	    response.sendRedirect("error.jsp?msg=Missing+orderID+in+request");
    	    return;
    	}
    	int orderID = Integer.parseInt(orderIDStr);
    	System.out.println("DEBUG: Parsed orderID = " + orderID);


        try (Connection conn = DB_Connections.getConnection()) {
            OrderedItemsinterfaceImpl orderedItemsDAO = new OrderedItemsinterfaceImpl(conn);
            List<OrderedItems> items = orderedItemsDAO.getOrderedItemsByOrderID(orderID);

            System.out.println("DEBUG: orderID = " + orderID);
            System.out.println("DEBUG: items.size() = " + items.size());

            request.setAttribute("items", items);
            request.getRequestDispatcher("OrderedItems.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?msg=Failed+to+load+items");
        }
    }
}
