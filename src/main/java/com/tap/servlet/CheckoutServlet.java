package com.tap.servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.daoImp.Cart;
import com.tap.daoImp.OrderDAOImp;
import com.tap.daoImp.OrderItemDAOImp;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkOut")
public class CheckoutServlet extends HttpServlet {

    private OrderDAOImp orderDAO;
    private OrderItemDAOImp orderItemDAO;

    @Override
    public void init() throws ServletException {
        orderDAO = new OrderDAOImp();
        orderItemDAO = new OrderItemDAOImp();
        System.out.println("CheckOutServlet initialized.");
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false); // Don't create session if it doesn't exist
        if (session == null || session.getAttribute("user") == null) {
            System.out.println("User not logged in. Redirecting to login page.");
            resp.sendRedirect("login.jsp");
            return;
        }

        Cart cart = (Cart) session.getAttribute("cart");
        User user = (User) session.getAttribute("user");

        if (cart != null && !cart.getAllItems().isEmpty()) {

            String paymentMethod = req.getParameter("paymentMethod");
            String address = req.getParameter("address");

            Order order = new Order();
            order.setUserId(user.getUserId());

            // Retrieve restaurantId from session
            Integer restaurantId = (Integer) session.getAttribute("restaurantId");
            order.setRestaurantId(restaurantId != null ? restaurantId : 0);

            order.setOrderDate(new Timestamp(System.currentTimeMillis()));
            order.setPaymentMode(paymentMethod);
            order.setStatus("Confirmed");
            

            double totalAmount = cart.getAllItems().values().stream()
                    .mapToDouble(item -> item.getPrice() * item.getQuantity()).sum();

            order.setTotalAmount(totalAmount);

            // Save order and get generated orderId
            int orderId = orderDAO.addOrder(order);
            order.setOrderId(orderId); // Important to store orderId in session for later

            // Save each item in the order
            for (CartItem item : cart.getAllItems().values()) {
                OrderItem oi = new OrderItem();
                oi.setOrderId(orderId);
                oi.setMenuId(item.getId());
                oi.setQuantity(item.getQuantity());
                oi.setTotalAmount(item.getQuantity() * item.getPrice());

                orderItemDAO.addOrderItem(oi);
            }

            // Store order for reference and clear cart
            session.setAttribute("order", order);
            session.removeAttribute("cart");

            System.out.println("Order placed successfully. Redirecting to confirmation.");
            resp.sendRedirect("OrderConfirmationServlet?orderId=" + orderId);


        } else {
            System.out.println("Cart is empty. Redirecting to cart page.");
            resp.sendRedirect("cart.jsp");
        }
    }
}
