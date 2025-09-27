package org.example;

public class SavingsAccount extends BankAccount {
    int withdrawalsThisMonth = 0;

    public SavingsAccount(String owner, double initialBalance) {
        super(owner,initialBalance);

    }

    @Override
    public boolean withdraw(double amount) {
        if(withdrawalsThisMonth >= 3) {
            System.out.println(getOwner() +" have already done 3 withdrawals this month. -Withdrawal denied.");
            return false;
        }
        boolean success = super.withdraw(amount);
        if(success) {
            withdrawalsThisMonth++;
        }
        return success;
    }

    public void resetWithdrawals() {
        withdrawalsThisMonth = 0;
        System.out.println("Withdrawals this month, is reset for "+getOwner());
    }
}
