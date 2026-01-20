package edu.utexas.austin.cs378;

class WithdrawThread extends Thread {
    private final BankAccount account;

    public WithdrawThread(BankAccount account) {
        this.account = account;
        setName("Withdraw-Thread");
    }

    @Override
    public void run() {
        // We withdraw 5 times $100
        for (int i = 0; i < 5; i++) {
            account.withdraw(100);

            try {

                Thread.sleep(800); // simulate work with some sleep time.

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
