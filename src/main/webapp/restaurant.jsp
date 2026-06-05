<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="java.util.List,com.tap.model.Restaurant" %>
<!DOCTYPE html>
<html lang="="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>Food Delivery - Restaurants</title>
  <link rel="stylesheet" href="style.css" />
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
</head>
<body>
  <header>
    <nav class="navbar">
      <div class="logo">
  <!-- <img src="./Yummigo.png" alt="Yummigo Logo" class="logo-img" /> -->
  <span>Yummigo</span>
</div>

      <div class="nav-center">
        <ul class="nav-links">
          <li><a href="#"> <!-- <img src="./homelogo.png" alt="Home" class="icon">--> Home</a></li>
          <li><a href="#">Restaurants</a></li>
          <li><a href="#">Offers</a></li>
          <li><a href="#">Contact</a></li>
        </ul>

       <!--   <div class="search-bar">
          <input type="text" placeholder="Search restaurants..." />
        </div>-->
      </div>

      <div class="nav-auth">
        <button class="btn-signin">Sign In</button>
        <button class="btn-signup">Sign Up</button>
      </div>
    </nav>
  </header>
<section class="hero-section">
  <video autoplay muted loop playsinline class="hero-video">
    <source src="restaurantimages/restaurantvideo.mp4" type="video/mp4" />
    
  </video>

  <div class="hero-overlay">
    <div class="hero-content">
      <h1>Order food. Discover best restaurants.</h1>
      <div class="hero-form">
        <div class="input-box">
          <i class="fa fa-map-marker-alt"></i>
          <input type="text" placeholder="Enter your delivery location" />
        </div>
        <div class="input-box">
          <i class="fa fa-search"></i>
          <input type="text" placeholder="Search Restaurant" />
        </div>
      </div>
    </div>
  </div>
</section>
  <main>
    <h1 class="section-title">Top Restaurants Near You</h1>
    <section class="restaurant-grid">
    
     <%
    List<Restaurant> restaurants = (List<Restaurant>)request.getAttribute("allRestaurants");

    for (Restaurant restaurant : restaurants) {
      %>
      <a href="menu?restaurantId=<%= restaurant.getRestaurantId() %>" class="restaurant-card-link">
  <div class="restaurant-card">
    <img src="<%= restaurant.getImagePath() %>" alt="<%= restaurant.getName() %>" />
    <h2><%= restaurant.getName() %></h2>
    <p><strong>Cuisine:</strong> <%= restaurant.getCuisineType() %></p>
    <p><%= restaurant.getAddress() %></p>
    <div class="info">
      <span>⏱ <%= restaurant.getDeliveryTime() %></span>
      <span>⭐ <%= restaurant.getRating() %></span>
    </div>
  </div>
</a>

<%
    }
%>
      
    </section>
  </main>

  <footer class="footer">
        <p>&copy; 2025 Yummigo. All rights reserved.</p>
    </footer>
</body>
</html>
