package edu.utexas.austin.cs378;

class BankAccountWithLock {
    private int balance = 0;

    // Explicit lock object
    private final Object lock = new Object();

    public void deposit(int amount) {
        synchronized (lock) {
            balance += amount;
            System.out.println(Thread.currentThread().getName()
                    + " deposited " + amount + ", Balance = " + balance);

            // Notify waiting threads
            lock.notify();
        }
    }

    public void withdraw(int amount) {
        synchronized (lock) {
            while (balance < amount) {
                System.out.println(Thread.currentThread().getName()
                        + " waiting to withdraw " + amount + ", Balance = " + balance);
                try {
                    lock.wait(); // wait on the lock object
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

            balance -= amount;
            System.out.println(Thread.currentThread().getName()
                    + " withdrew " + amount + ", Balance = " + balance);
        }
    }
}
