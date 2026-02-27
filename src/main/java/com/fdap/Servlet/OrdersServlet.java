package com.fdap.Servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import com.fdap.Impl.OrderedItemsinterfaceImpl;
import com.fdap.Impl.OrdersinterfaceImpl;
import com.fdap.Impl.PaymentinterfaceImpl;
import com.fdap.model.Cart;
import com.fdap.model.CartItem;
import com.fdap.model.Orders;
import com.fdap.model.Payment;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/placeOrder")
public class OrdersServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userID") == null) {
            response.sendRedirect("User_login.jsp?msg=Please+login+first");
            return;
        }

        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.getItems().isEmpty()) {
            response.sendRedirect("Cart.jsp?msg=Your+cart+is+empty");
            return;
        }

        int userID = (int) session.getAttribute("userID");
        int orderID = 0;

        try (Connection conn = DB_Connections.getConnection()) {
            conn.setAutoCommit(false);

            OrdersinterfaceImpl orderDAO = new OrdersinterfaceImpl(conn);
            OrderedItemsinterfaceImpl orderedItemDAO = new OrderedItemsinterfaceImpl(conn);

            // Insert into orders
            Orders order = new Orders(userID, cart.getRestaurantId(), cart.getTotalAmount(), "PENDING_PAYMENT", "INITIATED");
            orderID = orderDAO.insertOrder(order);
            session.setAttribute("orderID", orderID);

            // Insert into ordered items (trigger will auto increment menu popularity)
            for (CartItem ci : cart.getItems()) {
                orderedItemDAO.insertOrderedItem(orderID, ci.getMenuID(), ci.getQuantity(), ci.getPrice());
            }

            conn.commit(); // commit orders + ordered items

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?msg=Order+processing+failed");
            return;
        }

        // ✅ Now insert payment separately to avoid long transaction locks
        try (Connection conn2 = DB_Connections.getConnection()) {
            PaymentinterfaceImpl paymentDAO = new PaymentinterfaceImpl(conn2);
            paymentDAO.insertPayment(new Payment(orderID, "INITIATED", cart.getTotalAmount()));
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?msg=Payment+record+failed");
            return;
        }

        // ✅ Clear cart after everything done
        cart.clear();
        session.setAttribute("cart", cart);

        response.sendRedirect("Payment.jsp?orderID=" + orderID);
    }
}
