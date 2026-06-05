<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>User Registration - Yummigo</title>
    <link rel="stylesheet" href="register.css">
</head>
<body>

<div class="container">
    <h2>Register</h2>

    <!-- Show any message if set -->
    <%
        String message = (String) request.getAttribute("message");
        if (message != null) {
    %>
        <p class="message"><%= message %></p>
    <%
        }
    %>

    <form action="register" method="post">
        <label>Name:</label>
        <input type="text" name="name" required>

        <label>Username:</label>
        <input type="text" name="username" required>

        <label>Email:</label>
        <input type="email" name="email" required>
        
        <label>Password:</label>
        <input type="password" name="password" required>

        <label>Confirm Password:</label>
        <input type="password" name="confirmPassword" required>

        <label>Address:</label>
        <textarea name="address" rows="3" required></textarea>

        <label>Role:</label>
        <select name="role" required>
            <option value="" disabled selected>Select role</option>
            <option value="Customer">Customer</option>
            <option value="RestaurantAdmin">Restaurant Admin</option>
            <option value="DeliveryAgent">Delivery Agent</option>
            <option value="SuperAdmin">Super Admin</option>
        </select>

        <button type="submit" class="btn">Register</button>
    </form>

    <div class="login-link">
        <p>Already have an account? <a href="login.jsp">Login here</a></p>
    </div>
</div>

</body>
</html>
