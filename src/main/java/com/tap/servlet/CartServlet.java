package com.tap.servlet;

import java.io.IOException;

import com.tap.dao.MenuDAO;
import com.tap.daoImp.Cart;
import com.tap.daoImp.MenuDAOImp;
import com.tap.model.CartItem;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    // Allow POST requests
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        // Validate restaurantId
        String restParam = req.getParameter("restaurantId");
        if (restParam == null || restParam.isEmpty()) {
            resp.sendRedirect("menu.jsp");
            return;
        }

        int newRestaurantId = Integer.parseInt(restParam);
        Integer currentRestaurantId = (Integer) session.getAttribute("restaurantId");

        // Load or reset cart when restaurant changes
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || currentRestaurantId == null || currentRestaurantId != newRestaurantId) {
            cart = new Cart();
            session.setAttribute("cart", cart);
            session.setAttribute("restaurantId", newRestaurantId);
        }

        // Read action safely
        String action = req.getParameter("action");
        if (action == null) {
            resp.sendRedirect(req.getContextPath() + "/cart.jsp");
            return;
        }

        switch (action) {
            case "add":
                addItemToCart(req, cart);
                break;

            case "update":
                updateCartItem(req, cart);
                break;

            case "remove":
                removeItemFromCart(req, cart);
                break;

            default:
                break;
        }

        resp.sendRedirect(req.getContextPath() + "/cart.jsp");
    }

    /** Remove item */
    private void removeItemFromCart(HttpServletRequest req, Cart cart) {
        int itemId = Integer.parseInt(req.getParameter("itemId"));
        cart.removeItem(itemId);
    }

    /** Update quantity */
    private void updateCartItem(HttpServletRequest req, Cart cart) {
        int itemId = Integer.parseInt(req.getParameter("itemId"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        // Prevent quantity from dropping below 1
        if (quantity < 1) quantity = 1;

        cart.updateItem(itemId, quantity);
    }

    /** Add item to cart */
    private void addItemToCart(HttpServletRequest req, Cart cart) {

        int itemId = Integer.parseInt(req.getParameter("itemId"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        if (quantity < 1) quantity = 1; // safety

        MenuDAO menuDAO = new MenuDAOImp();
        Menu menuItem = menuDAO.getMenu(itemId);

        CartItem item = new CartItem();
        item.setId(menuItem.getMenuId());
        item.setName(menuItem.getItemName());
        item.setPrice(menuItem.getPrice());
        item.setQuantity(quantity);
        item.setDescription(menuItem.getDescription());
        item.setImageUrl(menuItem.getImagePath());

        cart.addCartToItem(item);
    }
}
