package com.java.threading;

import java.util.concurrent.locks.ReentrantLock;

public class BankAccountSynchronisedMethod {

    private int balance = 500;

   public synchronized void withdraw(int amount) {
        if (amount <= balance) {
            System.out.println(Thread.currentThread().getName() + " Withdrawing amount:" + amount);
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {

            }
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " Completed Withdrawl Remaining balance:" + balance);
        } else {
            System.out.println(Thread.currentThread().getName() + " Insufficient balance");
        }
    }
}