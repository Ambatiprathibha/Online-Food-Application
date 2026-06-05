<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
  <%@ page import="com.tap.daoImp.Cart,com.tap.model.CartItem" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Cart Item - Yummigo</title>
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="cart.css">
</head>
<body>

  <div class="cart-container">
    <h2>Your Cart</h2>
    
    <%
           Cart cart = (Cart) session.getAttribute("cart"); 
           Integer restaurantId = (Integer) session.getAttribute("restaurantId");
           if(cart != null && !cart.getAllItems().isEmpty()) {
               for (CartItem item : cart.getAllItems().values()) {
    %>

    <div class="cart-item">
      
      <div class="cart-item-details">
       <div class="item-image">
  			<img src="<%= item.getImageUrl() %>" alt="<%= item.getName() %>" class="cart-item-img">
		</div>

        <h3><%= item.getName() %></h3>
        <p><%= item.getDescription() %></p>
        <p>Price: <%= item.getPrice() %></p>
        <p>TotalPrice: <%=item.getTotalPrice() %> </p>
        
        <div class="quantity-controls">
          <!-- Decrease Button -->
          <form action="cart" method="post">
            <input type="hidden" name="itemId" value="<%= item.getId() %>">
            <input type="hidden" name="action" value="update">
             <input type="hidden" name="restaurantId" value="<%= session.getAttribute("restaurantId") %>">
            <input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
            <div class="quantity-controls">
    <!-- - and + buttons -->
            <button type="submit" class="qty-btn">-</button>
             </div>
          </form>
          
           <span class="quantity-display"><%= item.getQuantity() %></span>
          
        
         <!-- Increase Button -->
        <form action="cart" method="post">
          <input type="hidden" name="itemId" value="<%=item.getId() %>">
          <input type="hidden" name="action" value="update">
          <input type="hidden" name="restaurantId" value="<%= session.getAttribute("restaurantId") %>">
          <input type="hidden" name = "quantity" value="<%=item.getQuantity() + 1 %>">
          <div class="quantity-controls">
    <!-- - and + buttons -->
          <button type="submit" class="qty-btn">+</button>
         </div>
        </form>
      </div>
  
 <!-- Delete icon form below -->
    <form action="cart" method="post" class="delete-form">
      <input type="hidden" name="itemId" value="<%= item.getId() %>">
      <input type="hidden" name="action" value="remove">
      <input type="hidden" name="restaurantId" value="<%= session.getAttribute("restaurantId") %>">
      <div class="quantity-controls">
    <!-- - and + buttons -->
    <button type="submit" class="delete-btn">
        <img src="images/deleteimg.png" alt="Delete" class="delete-icon">
      </button>
     </div>
      
    </form>
</div>
</div>
  <%
      } // end for
    } else {
  %>
      <h1 class="empty-cart-message">Your cart is empty.</h1>
  <%
    } // end if
  %>

</div>

<%
    if (cart != null && !cart.getAllItems().isEmpty()) {
%>
    <div class="cart-summary">
      <h3>Grand Total: ₹<%= cart.getTotalPrice() %></h3>
      
      <div class="cart-actions">
  
  <a href="menu?restaurantId=<%= session.getAttribute("restaurantId") %>" class="action-btn">Add More Items</a>

  <a href="checkout.jsp?restaurantId=<%= session.getAttribute("restaurantId") %>" class="action-btn proceed-btn">Proceed to Checkout</a>
</div>
    </div>
<%
    }
%>

</div>

</body>
</html>
