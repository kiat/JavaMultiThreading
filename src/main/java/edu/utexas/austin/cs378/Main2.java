package edu.utexas.austin.cs378;

public class Main2 {
    public static void main(String[] args) {
        BankAccountWithLock sharedAccount = new BankAccountWithLock();

        Thread depositThread = new DepositThread2(sharedAccount);
        Thread withdrawThread = new WithdrawThread2(sharedAccount);

        depositThread.start();
        withdrawThread.start();
    }
}
