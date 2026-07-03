package com.finance.dao;

import com.finance.model.Expense;
import com.finance.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {

    public static boolean addExpense(Expense e) throws SQLException {
        String sql = "INSERT INTO expenses (user_id,title,amount,category,expense_date,notes) VALUES (?,?,?,?,?,?)";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, e.getUserId());
            ps.setString(2, e.getTitle());
            ps.setDouble(3, e.getAmount());
            ps.setString(4, e.getCategory());
            ps.setDate(5, e.getExpenseDate());
            ps.setString(6, e.getNotes());
            return ps.executeUpdate() == 1;
        }
    }

    public static boolean updateExpense(Expense e) throws SQLException {
        String sql = "UPDATE expenses SET title=?, amount=?, category=?, expense_date=?, notes=? WHERE id=? AND user_id=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getTitle());
            ps.setDouble(2, e.getAmount());
            ps.setString(3, e.getCategory());
            ps.setDate(4, e.getExpenseDate());
            ps.setString(5, e.getNotes());
            ps.setInt(6, e.getId());
            ps.setInt(7, e.getUserId());
            return ps.executeUpdate() == 1;
        }
    }

    public static boolean deleteExpense(int id, int userId) throws SQLException {
        String sql = "DELETE FROM expenses WHERE id=? AND user_id=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, userId);
            return ps.executeUpdate() == 1;
        }
    }

    public static Expense findById(int id, int userId) throws SQLException {
        String sql = "SELECT * FROM expenses WHERE id=? AND user_id=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id); ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Expense e = new Expense();
                    e.setId(rs.getInt("id"));
                    e.setUserId(rs.getInt("user_id"));
                    e.setTitle(rs.getString("title"));
                    e.setAmount(rs.getDouble("amount"));
                    e.setCategory(rs.getString("category"));
                    e.setExpenseDate(rs.getDate("expense_date"));
                    e.setNotes(rs.getString("notes"));
                    e.setCreatedAt(rs.getTimestamp("created_at"));
                    return e;
                }
            }
        }
        return null;
    }

    public static List<Expense> listByUser(int userId) throws SQLException {
        String sql = "SELECT * FROM expenses WHERE user_id=? ORDER BY expense_date DESC";
        List<Expense> list = new ArrayList<>();
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Expense e = new Expense();
                    e.setId(rs.getInt("id"));
                    e.setUserId(rs.getInt("user_id"));
                    e.setTitle(rs.getString("title"));
                    e.setAmount(rs.getDouble("amount"));
                    e.setCategory(rs.getString("category"));
                    e.setExpenseDate(rs.getDate("expense_date"));
                    e.setNotes(rs.getString("notes"));
                    e.setCreatedAt(rs.getTimestamp("created_at"));
                    list.add(e);
                }
            }
        }
        return list;
    }

    public static double totalForMonth(int userId, int year, int month) throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount),0) FROM expenses WHERE user_id=? AND YEAR(expense_date)=? AND MONTH(expense_date)=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)){
            ps.setInt(1,userId); ps.setInt(2,year); ps.setInt(3,month);
            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()) return rs.getDouble(1);
            }
        }
        return 0.0;
    }

    public static double totalForYear(int userId, int year) throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount),0) FROM expenses WHERE user_id=? AND YEAR(expense_date)=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)){
            ps.setInt(1,userId); ps.setInt(2,year);
            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()) return rs.getDouble(1);
            }
        }
        return 0.0;
    }

    public static List<CategoryTotal> totalsByCategoryForMonth(int userId, int year, int month) throws SQLException {
        String sql = "SELECT category, COALESCE(SUM(amount),0) as total FROM expenses WHERE user_id=? AND YEAR(expense_date)=? AND MONTH(expense_date)=? GROUP BY category ORDER BY total DESC";
        List<CategoryTotal> out = new ArrayList<>();
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)){
            ps.setInt(1,userId); ps.setInt(2,year); ps.setInt(3,month);
            try (ResultSet rs = ps.executeQuery()){
                while (rs.next()) out.add(new CategoryTotal(rs.getString("category"), rs.getDouble("total")));
            }
        }
        return out;
    }

    public static class CategoryTotal { public String category; public double total; public CategoryTotal(String c,double t){this.category=c;this.total=t;} }
}
