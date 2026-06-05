package com.tap.servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.dao.UserDAO;
import com.tap.daoImp.UserDAOImp;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet{

	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");
        String address = req.getParameter("address");
        String role = req.getParameter("role");
//        String createdDate = req.getParameter("createdDate");
//        String lastLoginDate = req.getParameter("lastLoginDate");

        if (!password.equals(confirmPassword)) {
            req.setAttribute("error", "Passwords do not match.");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        User user = new User(name, username, password, email,address, role, new Timestamp(System.currentTimeMillis()), null);
        UserDAO dao = new UserDAOImp();
        try {
            dao.addUser(user); // Will throw if fails
            req.setAttribute("message", "Registration successful! Please login.");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Registration failed! Try again.");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }

	}   
}
