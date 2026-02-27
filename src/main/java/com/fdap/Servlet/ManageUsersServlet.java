package com.fdap.Servlet;

import com.fdap.Impl.UserinterfaceImpl;
import com.fdap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/manageUsers")
public class ManageUsersServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        UserinterfaceImpl userDao = new UserinterfaceImpl();
        List<User> users = userDao.getAllUsers();
		request.setAttribute("users", users);
		request.getRequestDispatcher("ManageUsers.jsp").forward(request, response);
    }
}
