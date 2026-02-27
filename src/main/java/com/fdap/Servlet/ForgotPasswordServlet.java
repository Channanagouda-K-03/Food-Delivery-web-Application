package com.fdap.Servlet;

import com.fdap.Impl.UserinterfaceImpl;
import com.fdap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/ForgotPasswordServlet")
public class ForgotPasswordServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userNameOrEmail = request.getParameter("userNameOrEmail");
        UserinterfaceImpl userDao = new UserinterfaceImpl();
        User user = userDao.findUserByUsernameOrEmail(userNameOrEmail);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("resetUserID", user.getUserID());
            response.sendRedirect("ResetPassword.jsp");
        } else {
            request.setAttribute("error", "No user found with that username/email.");
            request.getRequestDispatcher("ForgotPassword.jsp").forward(request, response);
        }
    }
}
