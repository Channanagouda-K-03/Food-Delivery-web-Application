package com.fdap.Servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.fdap.Impl.DeliveryinterfaceImpl;
import com.fdap.model.Delivery;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/trackDelivery")
public class DeliveryServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int orderId = Integer.parseInt(request.getParameter("orderId"));

        DeliveryinterfaceImpl deliveryDAO = new DeliveryinterfaceImpl();
        Delivery delivery = null;
		try {
			delivery = deliveryDAO.getDeliveryInfo(orderId);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        request.setAttribute("delivery", delivery);
        request.getRequestDispatcher("delivery_status.jsp").forward(request, response);
    }
}
