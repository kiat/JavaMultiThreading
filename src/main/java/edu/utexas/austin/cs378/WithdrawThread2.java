package edu.utexas.austin.cs378;

class WithdrawThread2 extends Thread {
    private final BankAccountWithLock account;

    public WithdrawThread2(BankAccountWithLock account) {
        this.account = account;
        setName("Withdraw-Thread");
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            account.withdraw(100);
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
