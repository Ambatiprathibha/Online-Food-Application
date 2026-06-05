package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.daoImp.MenuDAOImp;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class MenuServlet extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int restId = Integer.parseInt(req.getParameter("restaurantId"));
		try {
			MenuDAO daoImp = new MenuDAOImp();
			
			List<Menu>allMenusByRestaurant = daoImp.getMenuByRestaurantId(restId);
			
			for(Menu menu:allMenusByRestaurant)
			{
				System.out.println(menu);
			}
			
			 if (allMenusByRestaurant == null || allMenusByRestaurant.isEmpty()) {
	                req.setAttribute("noMenusFound", true);
	            } else {
	                req.setAttribute("allMenusByRestaurant", allMenusByRestaurant);
	            }
			
			//req.setAttribute("allMenusByRestaurant", allMenusByRestaurant);
			
			RequestDispatcher rd = req.getRequestDispatcher("/menu.jsp");
			rd.forward(req, resp);
		}
		catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid restaurant ID format.");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Something went wrong.");
        }
	}

}
