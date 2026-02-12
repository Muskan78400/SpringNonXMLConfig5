package com.jsp.model;

import org.springframework.stereotype.Component;

@Component
public class Bank {

    private int accNo = 1001;
    private String name = "Muskan";
    private double balance = 60000;

    public int getAccNo() {
        return accNo;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public double deposit(double amount) {
        balance += amount;
        return balance;
    }

    public double withdraw(double amount) {
        balance -= amount;
        return balance;
    }
}
