/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author ACER
 */
public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount() {
        owner = "noname";
        balance = 0;
    }

    // getter
    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    // setter
    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
