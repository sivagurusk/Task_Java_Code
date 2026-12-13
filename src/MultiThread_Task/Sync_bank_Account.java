package MultiThread_Task;

class Bank {
    int balance = 5000;
    synchronized void withdraw(int amount) {
        System.out.println(
            Thread.currentThread().getName() + " trying to withdraw " + amount
        );
        if (balance >= amount) {
            System.out.println("Withdrawal Successful");
            balance = balance - amount;
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class Sync_bank_Account {
    public static void main(String[] args) {
        Bank account = new Bank();
        Thread t1 = new Thread(() -> {
            account.withdraw(4000);
        }, "Thread 1");

        Thread t2 = new Thread(() -> {
            account.withdraw(4000);
        }, "Thread 2");

        t1.start();
        t2.start();
    }
}