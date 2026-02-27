package com.fdap.Servlet;

import java.io.IOException;
import java.util.List;

import com.fdap.Impl.MenuinterfaceImpl;
import com.fdap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/Menu")
public class MenuServlet extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int restID=Integer.parseInt(req.getParameter("restaurantID"));
		
		MenuinterfaceImpl menuinterfaceImpl = new MenuinterfaceImpl();
		
		List<Menu> allMenus=menuinterfaceImpl.getAllMenus(restID);
		
		for (Menu menu : allMenus) {
			System.out.println(menu);
		}
		
		req.setAttribute("allMenus", allMenus);
		resp.setContentType("text/html");
		
		RequestDispatcher requestDispatcher = req.getRequestDispatcher("Menu.jsp");
		requestDispatcher.forward(req,resp);
		
	}

}
