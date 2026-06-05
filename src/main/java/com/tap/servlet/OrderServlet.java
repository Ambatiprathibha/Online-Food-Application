package com.tap.servlet;

import java.io.IOException;

import com.tap.daoImp.OrderDAOImp;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/OrderConfirmationServlet")
public class OrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private OrderDAOImp orderDAO = new OrderDAOImp();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String orderIdParam = request.getParameter("orderId");

        if (orderIdParam != null && !orderIdParam.isEmpty()) {
            try {
                int orderId = Integer.parseInt(orderIdParam);

                // Get delivery time from DAO
                String deliveryTime = orderDAO.getDeliveryTimeByOrderId(orderId);

                // Store data in request scope
                request.setAttribute("orderId", orderId);
                request.setAttribute("deliveryTime", deliveryTime);

            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid Order ID.");
            }
        } else {
            request.setAttribute("error", "Order ID is missing.");
        }

        // Forward to JSP
        request.getRequestDispatcher("orderconfirmation.jsp").forward(request, response);
    }
}
