package com.fdap.Servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import com.fdap.Impl.OrdersinterfaceImpl;
import com.fdap.Impl.PaymentinterfaceImpl;
import com.fdap.model.Payment;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/payOrder")
public class PaymentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String orderIDStr = request.getParameter("orderID");
        String paymentMethod = request.getParameter("paymentMethod");

        if (orderIDStr == null || orderIDStr.isEmpty()) {
            throw new IllegalArgumentException("Order ID is missing in payment request.");
        }

        int orderID = Integer.parseInt(orderIDStr);
        double amount = 0; // You would fetch this from orders table for safety

        try (Connection conn = DB_Connections.getConnection()) {
            conn.setAutoCommit(false);

            PaymentinterfaceImpl paymentDAO = new PaymentinterfaceImpl(conn);
            OrdersinterfaceImpl orderDAO = new OrdersinterfaceImpl(conn);

            // Fetch order amount securely
            amount = orderDAO.getOrderAmount(orderID);

            if ("COD".equals(paymentMethod)) {
                paymentDAO.insertPayment(new Payment(orderID, "PAID", amount, paymentMethod, "COD-" + orderID));
                orderDAO.updateOrderStatus(orderID, "CONFIRMED");
                conn.commit();
                response.sendRedirect("success.jsp?orderID=" + orderID);
            } else if ("UPI".equals(paymentMethod)) {
                String txnRef = generateTxnReference("UPI");
                paymentDAO.insertPayment(new Payment(orderID, "INITIATED", amount, "UPI", txnRef));
                conn.commit();
                request.setAttribute("txnRef", txnRef);
                request.setAttribute("orderID", orderID);
                request.getRequestDispatcher("upi.jsp").forward(request, response);
            } else if ("Card".equals(paymentMethod)) {
                String txnRef = generateTxnReference("CARD");
                paymentDAO.insertPayment(new Payment(orderID, "INITIATED", amount, "CARD", txnRef));
                conn.commit();
                request.setAttribute("txnRef", txnRef);
                request.setAttribute("orderID", orderID);
                request.getRequestDispatcher("card.jsp").forward(request, response);
            } else {
                throw new IllegalArgumentException("Invalid payment method selected.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?msg=Payment+processing+failed");
        }
    }

    private String generateTxnReference(String type) {
        return type + "-" + java.util.UUID.randomUUID().toString().substring(0, 8);
    }
}
