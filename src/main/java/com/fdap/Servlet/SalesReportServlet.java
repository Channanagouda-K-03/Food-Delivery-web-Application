package com.fdap.Servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.fdap.Impl.SalesReportinterfaceImpl;
import com.fdap.model.SalesRecord;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/salesReport")
public class SalesReportServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    	
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userID") == null) {
            response.sendRedirect("User_login.jsp?error=Please+login+first");
            return;
        }

        String role = (String) session.getAttribute("role");
        if (!"Super Admin".equals(role)) {
            response.sendRedirect("error.jsp?msg=Unauthorized+Access");
            return;
        }

        SalesReportinterfaceImpl dao = new SalesReportinterfaceImpl();
        List<SalesRecord> sales = null;
		try {
			sales = dao.getDailySalesReport();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        request.setAttribute("sales", sales);
        request.getRequestDispatcher("SalesReport.jsp").forward(request, response);
    }
}


