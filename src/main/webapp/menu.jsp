<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="java.util.List, com.tap.model.Menu" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Yummigo Food Menu</title>
    <link rel="stylesheet" href="menustyle.css">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
</head>
<body>
    <nav class="navbar">
        <div class="logo">
            <span>Yummigo</span>
        </div>
        <ul class="nav-links">
            <li><a href="#">Home</a></li>
            <li><a href="#menu">Menu</a></li>
            <li><a href="#about">About</a></li>
            <li><a href="#contact">Contact</a></li>
        </ul>
    </nav>

    <section class="menu-section" id="menu">
        <h1 class="section-title">Our Delicious Menu</h1>

        <%
            Boolean noMenus = (Boolean) request.getAttribute("noMenusFound");
            List<Menu> menus = (List<Menu>) request.getAttribute("allMenusByRestaurant");
        %>

        <% if (noMenus != null && noMenus) { %>
            <h2 style="text-align: center; color: red;">No menu items available for this restaurant.</h2>
        <% } else if (menus != null) { %>

        <!-- ✅ Menu Grid Container -->
        <div class="menu-grid">
            <% for (Menu menu : menus) { %>
                <div class="menu-card">
                    <img src="<%= menu.getImagePath() %>" alt="Item">
                    <div class="menu-info">
                        <h3><%= menu.getItemName() %></h3>
                        <p><%= menu.getDescription() %></p>
                        <div class="price-rating">
                            <span>₹ <%= menu.getPrice() %></span>
                            <span>⭐ <%= menu.getRatings() %></span>
                            
                            <form action="cart" method = "post">
                               <input type="hidden" name="itemId" value = "<%=menu.getMenuId() %>">
                               <input type = "hidden" name = "restaurantId" value = "<%=menu.getRestaurantId() %>">
                               <input type = "hidden" name = "quantity" value = 1>
                               <input type = "hidden" name = "action" value = "add">
                               <button type="submit">Add to Cart</button> 
                            </form>
                        </div>
                        <!--<button>Add to Cart</button>  -->
                    </div>
                </div>
            <% } %>
        </div>
        <% } %>
    </section>

    <footer class="footer">
        <p>&copy; 2025 Yummigo. All rights reserved.</p>
    </footer>
</body>
</html>