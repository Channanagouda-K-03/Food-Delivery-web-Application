package com.fdap.Servlet;

import java.io.IOException;

import com.fdap.model.Cart;
import com.fdap.model.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int menuID = Integer.parseInt(request.getParameter("menuID"));
            String itemName = request.getParameter("itemName");
            int quantity = Integer.parseInt(request.getParameter("quantity"));
            int price = Integer.parseInt(request.getParameter("price"));
            int restaurantID = Integer.parseInt(request.getParameter("restaurantID"));

            HttpSession session = request.getSession();
            Cart cart = (Cart) session.getAttribute("cart");

            if (cart == null) {
                cart = new Cart();
            }

            CartItem item = new CartItem(menuID, itemName, quantity, price);
            cart.addItemToCart(restaurantID, item);

            session.setAttribute("cart", cart);
            session.setAttribute("message", itemName + " added to cart!");

            cart.showCart(); // print to console for debug

            response.sendRedirect("Cart.jsp"); // or Menu.jsp
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
