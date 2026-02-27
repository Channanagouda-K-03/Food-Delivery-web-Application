package com.fdap.Servlet;



import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.fdap.Impl.MenuinterfaceImpl;
import com.fdap.model.Menu;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/searchMenu")
public class SearchMenuServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String searchText = request.getParameter("searchText");

        try (Connection conn = DB_Connections.getConnection()) {
            MenuinterfaceImpl menuDao = new MenuinterfaceImpl();
            List<Menu> menus = menuDao.searchMenus(searchText);

            request.setAttribute("menus", menus);
            request.setAttribute("searchText", searchText);
            request.getRequestDispatcher("SearchMenu.jsp").forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?msg=Failed+to+search+menus");
        }
    }
}
