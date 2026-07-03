<%@ page import="java.util.List" %>
<%@ page import="com.finance.model.Expense" %>
<%@ page session="true" %>
<%
    Object user = session.getAttribute("user");
    if (user==null) { response.sendRedirect(request.getContextPath()+"/login.jsp"); return; }
    String csrf = (String) session.getAttribute("csrfToken");
    List<Expense> expenses = (List<Expense>) request.getAttribute("expenses");
%>
<!DOCTYPE html>
<html>
<head><title>Dashboard</title></head>
<body>
<h2>Dashboard</h2>
<p><a href="reports">Reports</a> | <a href="#" onclick="document.getElementById('logout').submit();return false;">Logout</a></p>
<form id="logout" method="post" action="<%=request.getContextPath()%>/auth">
    <input type="hidden" name="action" value="logout" />
</form>
<p><a href="expense-form.jsp">Add Expense</a></p>
<table border="1">
    <tr><th>Date</th><th>Title</th><th>Category</th><th>Amount</th><th>Actions</th></tr>
    <% if (expenses!=null) {
        for(Expense e: expenses){ %>
        <tr>
            <td><%= e.getExpenseDate() %></td>
            <td><%= e.getTitle() %></td>
            <td><%= e.getCategory() %></td>
            <td><%= e.getAmount() %></td>
            <td>
                <form style="display:inline" method="get" action="expense-form.jsp">
                    <input type="hidden" name="id" value="<%=e.getId()%>" />
                    <button type="submit">Edit</button>
                </form>
                <form style="display:inline" method="post" action="expenses">
                    <input type="hidden" name="action" value="delete" />
                    <input type="hidden" name="id" value="<%=e.getId()%>" />
                    <input type="hidden" name="csrfToken" value="<%=csrf%>" />
                    <button type="submit" onclick="return confirm('Delete?')">Delete</button>
                </form>
            </td>
        </tr>
    <%  }
    } %>
</table>
</body>
</html>
