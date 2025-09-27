package org.example;

public class CheckingAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = -500;

    public CheckingAccount(String owner,double initialBalance) {
        super(owner,initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= OVERDRAFT_LIMIT) {
            balance -= amount;
            System.out.println(getOwner()+" withdrew "+amount+"kr -New Balance: "+ balance);
            return true;
        }
        System.out.println("Withdrawal failed (Overdraft limit reached for "+getOwner()+") Maximum overdraft limit is "+OVERDRAFT_LIMIT+"kr");
        return false;
    }

}
