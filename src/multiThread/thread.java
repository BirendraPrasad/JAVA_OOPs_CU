package multiThread;

class Print extends Thread {

    String name;

    public Print(String name) {
        this.name = name;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {

            try {
                Thread.sleep((long) (Math.random() * 1000));
            }
            catch (InterruptedException ie) {
                System.out.println("Thread Interrupted");
            }

            System.out.print(name);
        }
    }

    public static void main(String args[]) {

        Print a = new Print("*");
        Print b = new Print("-");
        Print c = new Print("=");

        a.start();
        b.start();
        c.start();
    }
}