package com.fdap.Servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import com.fdap.Impl.OrdersinterfaceImpl;
import com.fdap.Impl.PaymentinterfaceImpl;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/completePayment")
public class CompletePaymentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String orderIDStr = request.getParameter("orderID");
        String txnRef = request.getParameter("txnRef");
        String paymentMethod = request.getParameter("paymentMethod");

        if (orderIDStr == null || orderIDStr.isEmpty() || txnRef == null || paymentMethod == null) {
            response.sendRedirect("error.jsp?msg=Invalid+payment+confirmation+details");
            return;
        }

        int orderID = Integer.parseInt(orderIDStr);

        try (Connection conn = DB_Connections.getConnection()) {
            conn.setAutoCommit(false);

            PaymentinterfaceImpl paymentDAO = new PaymentinterfaceImpl(conn);
            OrdersinterfaceImpl orderDAO = new OrdersinterfaceImpl(conn);

            // 1. Mark payment as PAID
            paymentDAO.updatePaymentStatus(orderID, "PAID", paymentMethod);

            // 2. Mark order as CONFIRMED
            orderDAO.updateOrderStatus(orderID, "CONFIRMED");

            conn.commit();

            response.sendRedirect("success.jsp?orderID=" + orderID);

        } catch (SQLException e) {
            e.printStackTrace();
            try (Connection conn = DB_Connections.getConnection()) {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            response.sendRedirect("paymentFailed.jsp?orderID=" + orderID);
        }
    }
}
