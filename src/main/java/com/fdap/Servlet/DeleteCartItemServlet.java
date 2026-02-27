package com.fdap.Servlet;

import java.io.IOException;

import com.fdap.model.Cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/DeleteCartItemServlet")
public class DeleteCartItemServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int itemId = Integer.parseInt(request.getParameter("itemId"));

		HttpSession session = request.getSession();
		session.setAttribute("message", "Item removed from cart!");

		Cart cart = (Cart) session.getAttribute("cart");
		if (cart != null) {
			cart.deleteCartItem(itemId);
			session.setAttribute("cart", cart);
		}

		response.sendRedirect("Cart.jsp");
	}
}
