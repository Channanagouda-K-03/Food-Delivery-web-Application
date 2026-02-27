package com.fdap.Servlet;

import java.io.IOException;
import java.util.List;

import com.fdap.Impl.FavoritesDAOImpl;
import com.fdap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/FavoritesServlet")
public class FavoritesServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    	    throws ServletException, IOException {
    	    
    	    HttpSession session = request.getSession(false); // get session but don't create new
    	    if (session == null || session.getAttribute("userID") == null) {
    	        response.sendRedirect("User_login.jsp?msg=Please+login+first");
    	        return;
    	    }

    	    int userID = (Integer) session.getAttribute("userID");

    	    FavoritesDAOImpl favoritesDao = new FavoritesDAOImpl();
    	    List<Menu> favorites = favoritesDao.getUserFavorites(userID);

    	    request.setAttribute("favorites", favorites);
    	    request.getRequestDispatcher("MyFavorites.jsp").forward(request, response);
    	}
}


