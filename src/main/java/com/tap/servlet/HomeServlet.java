package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.daoImp.RestaurantDAOImp;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomeServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
			RestaurantDAO daoImp = new RestaurantDAOImp();
		    
			List<Restaurant>allRestaurants = daoImp.getAllRestaurants();
			for(Restaurant restaurant:allRestaurants) {
				System.out.println(restaurant);
			}
			req.setAttribute("allRestaurants", allRestaurants);
			
			RequestDispatcher rd = req.getRequestDispatcher("/restaurant.jsp");
			rd.forward(req, resp);
	}
}
