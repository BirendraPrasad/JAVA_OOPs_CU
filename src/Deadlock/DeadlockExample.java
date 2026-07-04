package Deadlock;

public class DeadlockExample {

    static class Resource {
        // Two shared resources used as locks
        static Object resource1 = new Object();
        static Object resource2 = new Object();
    }

    // Thread 1: Locks resource1 first, then resource2
    static class MyThread1 extends Thread {
        public void run() {
            synchronized (Resource.resource1) {
                System.out.println("Thread 1: Holding lock 1");

                // Introducing delay to make deadlock more likely
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("Thread 1: Waiting for lock 2");
                synchronized (Resource.resource2) {
                    System.out.println("Thread 1: Holding lock 1 and lock 2");
                }
            }
        }
    }

    // Thread 2: Locks resource2 first, then resource1 (Causes the Deadlock)
    static class MyThread2 extends Thread {
        public void run() {
            synchronized (Resource.resource2) {
                System.out.println("Thread 2: Holding lock 2");

                // Introducing delay to make deadlock more likely
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("Thread 2: Waiting for lock 1");
                synchronized (Resource.resource1) {
                    System.out.println("Thread 2: Holding lock 2 and lock 1");
                }
            }
        }
    }

    public void runDeadlock() {
        MyThread1 t1 = new MyThread1();
        MyThread2 t2 = new MyThread2();
        t1.start();
        t2.start();
    }

    public static void main(String[] args) {
        new DeadlockExample().runDeadlock();
    }
}