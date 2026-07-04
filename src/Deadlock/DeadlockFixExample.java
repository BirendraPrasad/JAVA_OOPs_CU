package Deadlock;

import java.util.Scanner;

class Account {
    private final int id;
    private int balance;

    public Account(int id, int balance) {
        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public void credit(int amount) {
        balance += amount;
    }

    public void debit(int amount) {
        balance -= amount;
    }

    public int getBalance() {
        return balance;
    }
}

public class DeadlockFixExample {

    // Fixed method using strict lock ordering based on Account ID
    public static void transfer(Account from, Account to, int amount) {
        Account firstLock;
        Account secondLock;

        // Enforce a global locking order regardless of the argument position
        if (from.getId() < to.getId()) {
            firstLock = from;
            secondLock = to;
        } else {
            firstLock = to;
            secondLock = from;
        }

        synchronized (firstLock) {
            System.out.println(Thread.currentThread().getName() + " locked Account " + firstLock.getId());

            // Artificial delay to prove deadlock is resolved
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            synchronized (secondLock) {
                System.out.println(Thread.currentThread().getName() + " locked Account " + secondLock.getId());
                from.debit(amount);
                to.credit(amount);
                System.out.println("Transferred " + amount + " from Account " + from.getId() + " to Account " + to.getId());
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter credit amount (e.g., 5000): ");
        int creditAmount = sc.nextInt();
        System.out.print("Enter debit amount (e.g., 500): ");
        int debitAmount = sc.nextInt();
        sc.close();

        // Assigning distinct IDs to avoid the deadlock scenario
        Account acc1 = new Account(1, creditAmount);
        Account acc2 = new Account(2, creditAmount);

        // Thread 1: transfer from acc1 to acc2
        Thread t1 = new Thread(() -> {
            transfer(acc1, acc2, debitAmount);
        }, "Thread-1");

        // Thread 2: transfer from acc2 to acc1
        Thread t2 = new Thread(() -> {
            transfer(acc2, acc1, debitAmount);
        }, "Thread-2");

        t1.start();
        t2.start();
    }
}