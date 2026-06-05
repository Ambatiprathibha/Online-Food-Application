<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Yummigo</title>
    <link rel="stylesheet" href="login.css">

    <script>
function togglePassword() {
    const passwordField = document.getElementById('password');
    const eyeIcon = event.target;
    if (passwordField.type === 'password') {
        passwordField.type = 'text';
        eyeIcon.textContent = '🙈';
    } else {
        passwordField.type = 'password';
        eyeIcon.textContent = '👁️';
    }
}
</script>

</head>
<body>
<div class="login-container">
    <h2>Welcome to Yummigo</h2>

    <form action="login" method="post">
        <input type="email" name="email" placeholder="Email" required><br/>
     <div class="password-wrapper">
	    <input type="password" id="password" name="password" placeholder="Password" required>
	    <span class="toggle-eye" onclick="togglePassword()">👁️</span>
     </div>

        <input type="submit" value="Login">
    </form>

    <div class="error">
        <%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %>
    </div>

    <div class="register-link">
        <p>Don't have an account? <a href="register.jsp">Register here</a></p>
    </div>
</div>
</body>
</html>
