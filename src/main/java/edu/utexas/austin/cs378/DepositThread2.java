package edu.utexas.austin.cs378;

class DepositThread2 extends Thread {
    private final BankAccountWithLock account;

    public DepositThread2(BankAccountWithLock account) {
        this.account = account;
        setName("Deposit-Thread");
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            account.deposit(100);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
