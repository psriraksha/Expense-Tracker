package com.finance.servlet;

import com.finance.dao.UserDAO;
import com.finance.model.User;
import com.finance.util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "AuthServlet", urlPatterns = {"/auth"})
public class AuthServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("register".equals(action)) register(req, resp);
            else if ("login".equals(action)) login(req, resp);
            else if ("logout".equals(action)) logout(req, resp);
            else resp.sendError(400);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void register(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException, ServletException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirm = req.getParameter("confirm");
        if (username==null||email==null||password==null||!password.equals(confirm)) {
            req.setAttribute("error","Invalid input or passwords do not match.");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }
        if (UserDAO.findByUsername(username) != null) {
            req.setAttribute("error","Username already exists.");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }
        byte[] salt = PasswordUtil.generateSalt();
        byte[] hash = PasswordUtil.hashPassword(password.toCharArray(), salt);
        boolean ok = UserDAO.createUser(username, email, hash, salt);
        if (ok) {
            resp.sendRedirect(req.getContextPath()+"/login.jsp?registered=1");
        } else {
            req.setAttribute("error","Registration failed.");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }
    }

    private void login(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException, ServletException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        if (username==null||password==null) { resp.sendRedirect("login.jsp"); return; }
        User u = UserDAO.findByUsername(username);
        if (u == null) {
            req.setAttribute("error","Invalid credentials.");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }
        boolean ok = PasswordUtil.isExpectedPassword(password.toCharArray(), u.getSalt(), u.getPasswordHash());
        if (ok) {
            HttpSession s = req.getSession(true);
            s.setAttribute("user", u);
            s.setAttribute("csrfToken", Long.toHexString(System.currentTimeMillis() ^ u.getId()));
            resp.sendRedirect(req.getContextPath()+"/expenses");
        } else {
            req.setAttribute("error","Invalid credentials.");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }

    private void logout(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession s = req.getSession(false);
        if (s != null) s.invalidate();
        resp.sendRedirect(req.getContextPath()+"/login.jsp");
    }
}
