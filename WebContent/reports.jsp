<%@ page import="java.util.List" %>
<%@ page import="com.finance.dao.ExpenseDAO.CategoryTotal" %>
<%@ page session="true" %>
<%
    if (session.getAttribute("user")==null) { response.sendRedirect(request.getContextPath()+"/login.jsp"); return; }
    double monthTotal = request.getAttribute("monthTotal")!=null? (Double)request.getAttribute("monthTotal") : 0.0;
    double yearTotal = request.getAttribute("yearTotal")!=null? (Double)request.getAttribute("yearTotal") : 0.0;
    List<CategoryTotal> cats = (List<CategoryTotal>) request.getAttribute("categories");
    String suggestion = (String) request.getAttribute("suggestion");
    int month = (Integer) request.getAttribute("reportMonth");
    int year = (Integer) request.getAttribute("reportYear");
%>
<!DOCTYPE html>
<html>
<head><title>Reports</title></head>
<body>
<h2>Reports for <%= year %>-<%= String.format("%02d", month) %></h2>
<p>Month total: <%= monthTotal %></p>
<p>Year total: <%= yearTotal %></p>
<h3>Top categories</h3>
<table border="1">
    <tr><th>Category</th><th>Total</th></tr>
    <% if (cats!=null) { for (CategoryTotal ct: cats){ %>
        <tr><td><%= ct.category %></td><td><%= ct.total %></td></tr>
    <% } } %>
</table>
<% if (suggestion!=null) { %>
    <h3>Suggestion</h3>
    <p><%= suggestion %></p>
<% } %>
<p><a href="expenses">Back to Dashboard</a></p>
</body>
</html>
