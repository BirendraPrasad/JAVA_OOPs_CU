package Multithreading;

import java.util.Scanner;

class SimpleThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getId() + " Value " + i);
            try {
                Thread.sleep(1000); // Simulate some work being done
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class thread_userinput {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter 'Y' to start the first thread: ");
        String input1 = scanner.nextLine();

        System.out.print("Enter 'Y' to start the second thread: ");
        String input2 = scanner.nextLine();
    }
}