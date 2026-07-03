<%@ page import="com.finance.dao.ExpenseDAO" %>
<%@ page import="com.finance.model.Expense" %>
<%@ page session="true" %>
<%
    Object user = session.getAttribute("user"); if (user==null){ response.sendRedirect(request.getContextPath()+"/login.jsp"); return; }
    String csrf = (String) session.getAttribute("csrfToken");
    String idParam = request.getParameter("id");
    Expense edit = null;
    if (idParam!=null){
        try{ int id = Integer.parseInt(idParam); edit = ExpenseDAO.findById(id, ((com.finance.model.User)user).getId()); }
        catch(Exception ex){ /* ignore */ }
    }
%>
<!DOCTYPE html>
<html>
<head><title><%= (edit==null?"Add":"Edit") %> Expense</title></head>
<body>
<h2><%= (edit==null?"Add":"Edit") %> Expense</h2>
<form method="post" action="expenses">
    <input type="hidden" name="action" value="<%= (edit==null?"add":"update") %>" />
    <% if (edit!=null) { %>
      <input type="hidden" name="id" value="<%=edit.getId()%>" />
    <% } %>
    <input type="hidden" name="csrfToken" value="<%=csrf%>" />
    <label>Title: <input name="title" required value="<%= (edit!=null?edit.getTitle():"") %>"/></label><br/>
    <label>Amount: <input name="amount" required value="<%= (edit!=null?edit.getAmount():"") %>"/></label><br/>
    <label>Category:
        <select name="category" required>
            <option value="Food" <%= (edit!=null && "Food".equals(edit.getCategory()))?"selected":""%>>Food</option>
            <option value="Travel" <%= (edit!=null && "Travel".equals(edit.getCategory()))?"selected":""%>>Travel</option>
            <option value="Utilities" <%= (edit!=null && "Utilities".equals(edit.getCategory()))?"selected":""%>>Utilities</option>
            <option value="Entertainment" <%= (edit!=null && "Entertainment".equals(edit.getCategory()))?"selected":""%>>Entertainment</option>
            <option value="Health" <%= (edit!=null && "Health".equals(edit.getCategory()))?"selected":""%>>Health</option>
            <option value="Other" <%= (edit!=null && "Other".equals(edit.getCategory()))?"selected":""%>>Other</option>
        </select>
    </label><br/>
    <label>Date: <input name="expenseDate" type="date" required value="<%= (edit!=null?edit.getExpenseDate():java.sql.Date.valueOf(java.time.LocalDate.now())) %>"/></label><br/>
    <label>Notes: <textarea name="notes"><%= (edit!=null?edit.getNotes():"") %></textarea></label><br/>
    <button type="submit">Save</button>
</form>
<p><a href="expenses">Back</a></p>
</body>
</html>
