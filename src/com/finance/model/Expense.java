package com.finance.model;

import java.sql.Date;
import java.sql.Timestamp;

public class Expense {
    private int id;
    private int userId;
    private String title;
    private double amount;
    private String category;
    private Date expenseDate;
    private String notes;
    private Timestamp createdAt;

    public Expense() {}

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public int getUserId(){return userId;} public void setUserId(int uid){this.userId=uid;}
    public String getTitle(){return title;} public void setTitle(String t){this.title=t;}
    public double getAmount(){return amount;} public void setAmount(double a){this.amount=a;}
    public String getCategory(){return category;} public void setCategory(String c){this.category=c;}
    public Date getExpenseDate(){return expenseDate;} public void setExpenseDate(Date d){this.expenseDate=d;}
    public String getNotes(){return notes;} public void setNotes(String n){this.notes=n;}
    public Timestamp getCreatedAt(){return createdAt;} public void setCreatedAt(Timestamp t){this.createdAt=t;}
}
