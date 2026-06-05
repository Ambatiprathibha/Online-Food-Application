package com.tap.servlet;

import java.io.IOException;

import com.tap.daoImp.UserDAOImp;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {

	    String email = req.getParameter("email");
	    String password = req.getParameter("password");

	    User user = UserDAOImp.validateUser(email, password);

	    if (user != null) {
	        HttpSession session = req.getSession();
	        session.setAttribute("user", user);

	        // Check if we need to redirect back to checkout or any protected page
	        String redirectPage = (String) session.getAttribute("redirectAfterLogin");
	        if (redirectPage != null) {
	            session.removeAttribute("redirectAfterLogin");
	            resp.sendRedirect(redirectPage);
	        } else {
	            resp.sendRedirect("checkout.jsp");
	        }

	    } else {
	        req.setAttribute("error", "Invalid email or password.");
	        req.getRequestDispatcher("login.jsp").forward(req, resp);
	    }
	}

}
