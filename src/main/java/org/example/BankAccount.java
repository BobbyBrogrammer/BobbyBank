package org.example;

public class BankAccount {
    private String owner;
    protected double balance;

    public BankAccount(String owner,double initialBalance) {
        this.owner = owner;
        this.balance = initialBalance;

    }

    public double getBalance() {
        return balance;
    }
    public String getOwner() {
        return owner;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(owner + " deposited "+amount+"kr -New Balance: "+balance+"kr");
        }
    }

    public boolean withdraw(double amount) {
        if(amount > 0 && amount >= amount) {
            balance -= amount;
            System.out.println(owner +" withdrew "+amount+"kr -New Balance: "+balance+"kr");
            return true;
        }
        System.out.println("Withdraw failed for: "+owner);
        return false;
    }
}



