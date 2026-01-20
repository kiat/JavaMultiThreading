package edu.utexas.austin.cs378;

class BankAccount {
    private int balance = 0;

    // synchronized method (locks on this object)
    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName()
                + " deposited " + amount + ", Balance = " + balance);

        // notify waiting threads that balance has changed
        notify();
    }

    // synchronized method (locks on this object)
    public synchronized void withdraw(int amount) {
        while (balance < amount) {
            System.out.println(Thread.currentThread().getName()
                    + " waiting to withdraw " + amount + ", Balance = " + balance);
            try {
                wait(); // release lock and wait
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        balance -= amount;
        System.out.println(Thread.currentThread().getName()
                + " withdrew " + amount + ", Balance = " + balance);
    }
}
