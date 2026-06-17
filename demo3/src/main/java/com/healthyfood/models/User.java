package com.healthyfood.models;

public class User {
    private static int nextId = 1;
    private int id;
    private String username;
    private String password;
    private String email;
    private double cardBalance;

    public User(String username, String password, String email) {
        this.id = nextId++;
        this.username = username;
        this.password = password;
        this.email = email;
        this.cardBalance = 0.0;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public double getCardBalance() { return cardBalance; }
    public void setCardBalance(double cardBalance) { this.cardBalance = cardBalance; }

    public void addBalance(double amount) {
        this.cardBalance += amount;
    }

    public boolean subtractBalance(double amount) {
        if (this.cardBalance >= amount) {
            this.cardBalance -= amount;
            return true;
        }
        return false;
    }
}