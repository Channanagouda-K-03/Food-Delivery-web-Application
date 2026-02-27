package com.fdap.Servlet;



import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fdap.model.Menu;
import com.fdap.model.TrendingMenus;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/trendingMenus")
public class TrendingMenusServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Menu> trendingMenus = new ArrayList<>();

        try (Connection conn = DB_Connections.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM menu WHERE orders_count >= 5")) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Menu menu = new Menu();
                menu.setMenuID(rs.getInt("menuID"));
                menu.setRestaurantID(rs.getInt("restaurantID"));
                menu.setItemName(rs.getString("itemName"));
                menu.setPrice(rs.getInt("price"));
                menu.setDescription(rs.getString("description"));
                menu.setImagePath(rs.getString("imagePath"));

                trendingMenus.add(menu);
                System.out.println(menu);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("trendingMenus", trendingMenus);
        request.getRequestDispatcher("TrendingMenu.jsp").forward(request, response);
    }
}
