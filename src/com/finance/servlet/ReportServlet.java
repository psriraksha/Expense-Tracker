package com.finance.servlet;

import com.finance.dao.ExpenseDAO;
import com.finance.dao.ExpenseDAO.CategoryTotal;
import com.finance.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name="ReportServlet", urlPatterns = {"/reports"})
public class ReportServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s==null || s.getAttribute("user")==null) { resp.sendRedirect(req.getContextPath()+"/login.jsp"); return; }
        User u = (User) s.getAttribute("user");
        int year =  java.time.LocalDate.now().getYear();
        int month = java.time.LocalDate.now().getMonthValue();
        try {
            String yparam = req.getParameter("year"); if (yparam!=null) year = Integer.parseInt(yparam);
            String mparam = req.getParameter("month"); if (mparam!=null) month = Integer.parseInt(mparam);

            double monthTotal = ExpenseDAO.totalForMonth(u.getId(), year, month);
            double yearTotal = ExpenseDAO.totalForYear(u.getId(), year);
            List<CategoryTotal> categories = ExpenseDAO.totalsByCategoryForMonth(u.getId(), year, month);

            req.setAttribute("monthTotal", monthTotal);
            req.setAttribute("yearTotal", yearTotal);
            req.setAttribute("categories", categories);
            req.setAttribute("reportMonth", month);
            req.setAttribute("reportYear", year);

            if (categories!=null && !categories.isEmpty()){
                CategoryTotal top = categories.get(0);
                String suggestion = String.format("You spent %.2f on %s in %d-%02d. Consider reducing %s by 10%% next month to save %.2f.", top.total, top.category, year, month, top.category, top.total*0.10);
                req.setAttribute("suggestion", suggestion);
            }

            req.getRequestDispatcher("reports.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
