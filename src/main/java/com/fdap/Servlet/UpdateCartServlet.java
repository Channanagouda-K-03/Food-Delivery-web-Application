package com.fdap.Servlet;

import java.io.IOException;

import com.fdap.model.Cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/UpdateCartServlet")
public class UpdateCartServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int itemId = Integer.parseInt(request.getParameter("itemId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        HttpSession session = request.getSession();
        session.setAttribute("message", "Item updated!");
        Cart cart = (Cart) session.getAttribute("cart");
        

        if (cart != null) {
            cart.updateCartItem(itemId, quantity);
            session.setAttribute("cart", cart);
        }

        response.sendRedirect("Cart.jsp");
    }
}

