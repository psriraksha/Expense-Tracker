<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head><title>Register</title></head>
<body>
<h2>Register</h2>
<form method="post" action="<%=request.getContextPath()%>/auth">
    <input type="hidden" name="action" value="register" />
    <label>Username: <input name="username" required /></label><br/>
    <label>Email: <input name="email" type="email" required /></label><br/>
    <label>Password: <input name="password" type="password" required /></label><br/>
    <label>Confirm: <input name="confirm" type="password" required /></label><br/>
    <button type="submit">Register</button>
</form>
<% if (request.getAttribute("error")!=null) { %>
    <p style="color:red"><%= request.getAttribute("error") %></p>
<% } %>
<p><a href="login.jsp">Login</a></p>
</body>
</html>
