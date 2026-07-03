package com.finance.servlet;

import com.finance.dao.ExpenseDAO;
import com.finance.model.Expense;
import com.finance.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name="ExpenseServlet", urlPatterns = {"/expenses"})
public class ExpenseServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s==null || s.getAttribute("user")==null) { resp.sendRedirect(req.getContextPath()+"/login.jsp"); return; }
        User u = (User) s.getAttribute("user");
        try {
            List<Expense> list = ExpenseDAO.listByUser(u.getId());
            req.setAttribute("expenses", list);
            req.getRequestDispatcher("dashboard.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        HttpSession s = req.getSession(false);
        if (s==null || s.getAttribute("user")==null) { resp.sendRedirect(req.getContextPath()+"/login.jsp"); return; }
        User u = (User) s.getAttribute("user");
        String _action = req.getParameter("action");
        String csrf = req.getParameter("csrfToken");
        String sessionCsrf = (String) s.getAttribute("csrfToken");
        if (sessionCsrf==null || !sessionCsrf.equals(csrf)) { resp.sendError(403, "CSRF"); return; }

        try {
            if ("add".equals(_action)) {
                Expense e = new Expense();
                e.setUserId(u.getId());
                e.setTitle(req.getParameter("title"));
                e.setAmount(Double.parseDouble(req.getParameter("amount")));
                e.setCategory(req.getParameter("category"));
                e.setExpenseDate(Date.valueOf(req.getParameter("expenseDate")));
                e.setNotes(req.getParameter("notes"));
                ExpenseDAO.addExpense(e);
            } else if ("update".equals(_action)) {
                Expense e = ExpenseDAO.findById(Integer.parseInt(req.getParameter("id")), u.getId());
                if (e!=null) {
                    e.setTitle(req.getParameter("title"));
                    e.setAmount(Double.parseDouble(req.getParameter("amount")));
                    e.setCategory(req.getParameter("category"));
                    e.setExpenseDate(Date.valueOf(req.getParameter("expenseDate")));
                    e.setNotes(req.getParameter("notes"));
                    ExpenseDAO.updateExpense(e);
                }
            } else if ("delete".equals(_action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                ExpenseDAO.deleteExpense(id, u.getId());
            }
            resp.sendRedirect(req.getContextPath()+"/expenses");
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }
}
