/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop_exam;

import java.sql.Statement;

/**
 *
 * @author EMMA
 */

public abstract class Account implements Statement {
    private final String accountNumber;
    private double balance;
    
    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public double getBalance() {
        return balance;
    }
    
    protected void setBalance(double balance) {
        this.balance = balance;
    }
    
    public String generateStatement() {
        return "Account Number: " + accountNumber + 
               "\nCurrent Balance: UGX " + String.format("%.2f", balance);
    }
    
    public abstract void withdraw(double amount);
    public abstract void deposit(double amount);
}