package edu.utexas.austin.cs378;

class DepositThread extends Thread {
    private final BankAccount account;

    public DepositThread(BankAccount account) {
        this.account = account;
        setName("Deposit-Thread");
    }

    @Override
    public void run() {
        // We deposit 5 times $100
        for (int i = 0; i < 5; i++) {
            account.deposit(100);
            try {
                Thread.sleep(500); // simulate work with some sleep time.
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
