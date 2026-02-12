package com.jsp;

import com.jsp.config.Config;
import com.jsp.model.Bank;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new AnnotationConfigApplicationContext(Config.class);

        Bank b = context.getBean(Bank.class);

        System.out.println("Account No: " + b.getAccNo());
        System.out.println("Name: " + b.getName());
        System.out.println("Balance: " + b.getBalance());

        b.deposit(5000);
        System.out.println("After Deposit: " + b.getBalance());

        b.withdraw(2000);
        System.out.println("After Withdraw: " + b.getBalance());

        context.close();
    }
}
