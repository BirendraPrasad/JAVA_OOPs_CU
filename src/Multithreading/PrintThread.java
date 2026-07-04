package Multithreading;

public class PrintThread extends Thread {
    String name;

    public PrintThread(String name) {
        this.name = name;
    }

    public void run() {
        for (int i = 1; i <= 500; i++) {
            try {
                sleep((long)(Math.random() * 1000));
            } catch (InterruptedException ie) {
                // Exception handled silently
            }
            System.out.print(name);
        }
    }

    public static void main(String args[]) {
        PrintThread a = new PrintThread("* ");
        PrintThread b = new PrintThread(" -");
        PrintThread c = new PrintThread(" #");
       // PrintThread d = new PrintThread("    ");


        a.start();
        b.start();
        c.start();
     //   d.start();
    }
}