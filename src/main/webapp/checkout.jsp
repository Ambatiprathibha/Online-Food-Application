<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!--<%@ page import="com.proj.models.*" %> -->
 <%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%> 
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>Checkout</title>
  <link rel="stylesheet" href="checkout.css" />
</head>
<body>
  <div class="checkout-container">
    <header>
      <h1>Checkout</h1>
    </header>

    <form action="checkOut" method="post">
      <section class="address-form">
        <h2>Enter Delivery Address</h2>
        <div class="form-group">
          <label for="name">Full Name:</label>
          <input type="text" id="name" name="name" placeholder="Ex:Prathibha" required>
        </div>
        <div class="form-group">
          <label for="address">Street Address:</label>
          <input type="text" id="address" name="address" placeholder="Ex:123 Main St" required>
        </div>
        <div class="form-group">
          <label for="city">City:</label>
          <input type="text" id="city" name="city" placeholder="Ex:Anytown" required>
        </div>
        <div class="form-group">
          <label for="zip">Zip Code:</label>
          <input type="text" id="zip" name="zip" placeholder="Ex:12345" required>
        </div>
      </section>

      <section class="payment-options">
        <h2>Select Payment Method</h2>
        <div class="form-group">
          <label for="paymentMethod">Payment Method:</label>
          <select name="paymentMethod" id="paymentMethod" onchange="toggleCardDetails()" required>
            <option value="">-- Select --</option>
            <option value="creditCard">Credit Card</option>
            <option value="paypal">PayPal</option>
            <option value="phone pe">PhonePe</option>
            <option value="paytm">Paytm</option>
            <option value="cashOnDelivery">Cash on Delivery</option>
          </select>
        </div>

        <div class="card-details" id="cardDetails" style="display: none;">
          <div class="form-group">
            <label for="cardNumber">Card Number:</label>
            <input type="text" id="cardNumber" name="cardNumber" placeholder="1234-5678-9012-3456">
          </div>
          <div class="form-group">
            <label for="expiry">Expiry Date:</label>
            <input type="text" id="expiry" name="expiry" placeholder="MM/YY">
          </div>
          <div class="form-group">
            <label for="cvv">CVV:</label>
            <input type="text" id="cvv" name="cvv" placeholder="123">
          </div>
        </div>
      </section>

      <button type="submit" id="placeOrder">Place Order</button>
    </form>
  </div>

  <script>
    function toggleCardDetails() {
      const paymentMethod = document.getElementById("paymentMethod").value;
      const cardDetails = document.getElementById("cardDetails");

      if (paymentMethod === "creditCard") {
        cardDetails.style.display = "block";
      } else {
        cardDetails.style.display = "none";
      }
    }
  </script>
</body>
</html>
