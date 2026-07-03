package com.finance.model;

import java.sql.Timestamp;

public class User {
    private int id;
    private String username;
    private String email;
    private byte[] passwordHash;
    private byte[] salt;
    private Timestamp createdAt;

    public User() {}
    public User(int id, String username, String email) {
        this.id = id; this.username = username; this.email = email;
    }
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getUsername(){return username;} public void setUsername(String u){this.username=u;}
    public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
    public byte[] getPasswordHash(){return passwordHash;} public void setPasswordHash(byte[] h){this.passwordHash=h;}
    public byte[] getSalt(){return salt;} public void setSalt(byte[] s){this.salt=s;}
    public Timestamp getCreatedAt(){return createdAt;} public void setCreatedAt(Timestamp t){this.createdAt=t;}
}
