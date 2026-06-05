<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Order Confirmation</title>
    <link rel="icon" type="image/png" href="images/food app header logo.png">
    <link rel="stylesheet" href="orderconfirmation.css">
</head>
<body>

<div class="confirmation-container">
    <h1>🎉 Order Confirmed!</h1>
    <p>Your order <strong>#<%= request.getAttribute("orderId") %></strong> has been placed successfully.</p>
    <p>Estimated delivery time: 
        <strong><%= request.getAttribute("deliveryTime") %></strong> minutes ⏱
    </p>
    <a href="home" class="btn-home">Back to Home</a>
</div>

<!-- Delivery guy moving image -->
<div class="moving-image-container">
    <img src="deliveryImages/Delivery Scooter.png" alt="Scooter Delivery" class="moving-image">
</div>

<!-- Road -->
<div class="road"></div>

</body>
</html>
