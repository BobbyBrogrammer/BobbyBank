package org.example;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ArrayList<BankAccount> bankAccounts = new ArrayList<>();
        SavingsAccount sa = new SavingsAccount("Bob",3000);
        CheckingAccount ca = new CheckingAccount("Dylan",2000);

        bankAccounts.add(sa);
        bankAccounts.add(ca);
        sa.withdraw(500);
        sa.withdraw(500);
        sa.withdraw(500);
        sa.withdraw(500);
        System.out.println();

        ca.withdraw(1000);
        ca.withdraw(1500);
        ca.withdraw(100);


    }
}