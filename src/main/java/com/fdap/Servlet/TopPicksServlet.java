package com.fdap.Servlet;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import com.fdap.Impl.MenuinterfaceImpl;
import com.fdap.model.Menu;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/topPicks")
	public class TopPicksServlet extends HttpServlet {
	    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        try (Connection conn = DB_Connections.getConnection()) {
	            MenuinterfaceImpl menuDAO = new MenuinterfaceImpl();
	            List<Menu> topPicks = menuDAO.getTopPicks();
	            
	            for (Menu menu : topPicks) {
					System.out.println(menu);
				}
	            
	            request.setAttribute("topPicks", topPicks);
	            request.getRequestDispatcher("TopPicks.jsp").forward(request, response);
	        } catch (Exception e) {
	            e.printStackTrace();
	            response.sendRedirect("error.jsp?msg=Could+not+load+top+picks");
	        }
	    }
	}


