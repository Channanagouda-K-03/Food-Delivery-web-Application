package com.fdap.Servlet;

import com.fdap.Impl.UserinterfaceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/ResetPasswordServlet")
public class ResetPasswordServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("resetUserID");

        if (userId == null) {
            response.sendRedirect("ForgotPassword.jsp?error=Session expired. Try again.");
            return;
        }

        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Passwords do not match.");
            request.getRequestDispatcher("ResetPassword.jsp").forward(request, response);
            return;
        }

        UserinterfaceImpl userDao = new UserinterfaceImpl();
        boolean updated = userDao.updatePassword(userId, password);

        if (updated) {
            session.removeAttribute("resetUserID");
            response.sendRedirect("User_login.jsp?msg=Password+updated+successfully");
        } else {
            response.sendRedirect("ResetPassword.jsp?error=Failed to update password");
        }
    }
}
