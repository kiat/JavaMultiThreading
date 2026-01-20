package edu.utexas.austin.cs378;

public class Main {

  /**
   * A main method to run examples.
   * Creates two Threads and starts them.
   * @param args not used
   */
      public static void main(String[] args) {
          BankAccount sharedAccount = new BankAccount();

          Thread depositThread = new DepositThread(sharedAccount);
          Thread withdrawThread = new WithdrawThread(sharedAccount);

          depositThread.start();
          withdrawThread.start();
      }

}
