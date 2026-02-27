package com.fdap.Servlet;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.UUID;

import com.fdap.Impl.MenuinterfaceImpl;
import com.fdap.model.Menu;
import com.fdap.util.DB_Connections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/addMenu")
@MultipartConfig
public class AddMenuServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String itemName = request.getParameter("itemName");
        String description = request.getParameter("description");
        int price = Integer.parseInt(request.getParameter("price"));
        int restaurantID = Integer.parseInt(request.getParameter("restaurantID"));

        // Handle file upload
        Part part = request.getPart("image");
        String originalFileName = Paths.get(part.getSubmittedFileName()).getFileName().toString();
        String ext = "";

        int i = originalFileName.lastIndexOf('.');
        if (i >= 0) {
            ext = originalFileName.substring(i);
        }

        // Generate unique file name
        String fileName = UUID.randomUUID().toString() + ext;

        // Ensure upload dir exists
        String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        // Save file on server
        part.write(uploadPath + File.separator + fileName);

        // Prepare relative path for DB
        String dbImagePath = "uploads/" + fileName;

        // Save menu in DB
        try (Connection conn = DB_Connections.getConnection()) {
            Menu menu = new Menu();
            menu.setItemName(itemName);
            menu.setPrice(price);
            menu.setRestaurantID(restaurantID);
            menu.setImagePath(dbImagePath);

            MenuinterfaceImpl dao = new MenuinterfaceImpl();
            dao.addMenu(menu);

            response.sendRedirect("viewMenus?msg=Menu+added+successfully");
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error1.jsp?msg=Failed+to+add+menu");
        }
    }
}
