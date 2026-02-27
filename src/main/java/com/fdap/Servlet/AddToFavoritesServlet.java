package com.fdap.Servlet;

import java.io.IOException;

import com.fdap.Impl.FavoritesDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddToFavoritesServlet")
public class AddToFavoritesServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        
        String menuIDParam = request.getParameter("menuID");
        String userIDParam = request.getParameter("userID");

        System.out.println("AddToFavoritesServlet - menuID: '" + menuIDParam + "', userID: '" + userIDParam + "'");

        if (menuIDParam == null || menuIDParam.trim().isEmpty() ||
            userIDParam == null || userIDParam.trim().isEmpty()) {
            
            response.sendRedirect("Menu.jsp?msg=Invalid+input");
            return;
        }

        try {
            int menuID = Integer.parseInt(menuIDParam.trim());
            int userID = Integer.parseInt(userIDParam.trim());

            FavoritesDAOImpl favoritesDao = new FavoritesDAOImpl();
            boolean success = favoritesDao.addFavorite(userID, menuID);
            
            
          


            if (success) {
            	response.setContentType("text/html");
        		response.getWriter().println("<script type='text/javascript'>");
        		response.getWriter().println("alert('Added to favorites successfully!');");
        		response.getWriter().println("location='FavoritesServlet';"); // or wherever you want to redirect
        		response.getWriter().println("</script>");

                //response.sendRedirect("Home.jsp?msg=FavoriteAdded");
            } else {
            	response.setContentType("text/html");
        		response.getWriter().println("<script type='text/javascript'>");
        		response.getWriter().println("alert('Already Exists!');");
        		response.getWriter().println("location='FavoritesServlet';"); // or wherever you want to redirect
        		response.getWriter().println("</script>");
        		
                //response.sendRedirect("Home.jsp?msg=AlreadyExistsOrFailed");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid number format: menuID='" + menuIDParam + "', userID='" + userIDParam + "'");
            response.sendRedirect("Home.jsp?msg=Invalid+number+format");
        }
    }
}
