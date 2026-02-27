package com.fdap.Servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.fdap.Impl.MenuinterfaceImpl;
import com.fdap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewMenus")
public class ViewMenusServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
    	Integer restaurantIDObj = (Integer) request.getSession().getAttribute("restaurantID");
    	if (restaurantIDObj == null) {
    	    response.sendRedirect("error.jsp?msg=Session+expired+or+invalid+login");
    	    return;
    	}
    	int restaurantID = restaurantIDObj;

    
        MenuinterfaceImpl menuDao = new MenuinterfaceImpl();
        try {
            List<Menu> menus =(List<Menu>) menuDao.getMenuByRestaurantID(restaurantID);
            request.setAttribute("menus", menus);
            request.getRequestDispatcher("viewMenus.jsp").forward(request, response);
            
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?msg=Failed+to+load+menus");
        }
    }
}

