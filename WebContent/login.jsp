<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head><title>Login</title></head>
<body>
<h2>Login</h2>
<% if (request.getParameter("registered")!=null) { %>
    <p>Registration successful. Login now.</p>
<% } %>
<form method="post" action="<%=request.getContextPath()%>/auth">
    <input type="hidden" name="action" value="login" />
    <label>Username: <input name="username" required /></label><br/>
    <label>Password: <input name="password" type="password" required /></label><br/>
    <button type="submit">Login</button>
</form>
<p><a href="register.jsp">Register</a></p>
<% if (request.getAttribute("error")!=null) { %>
    <p style="color:red"><%= request.getAttribute("error") %></p>
<% } %>
</body>
</html>
