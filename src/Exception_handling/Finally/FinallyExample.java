package Exception_handling.Finally;

class FinallyExample {
    public static void main(String args[]) {
        try {
            System.out.println("Inside try block");

            // This throws an ArithmeticException (divide by zero)
            int data = 25 / 0;
            System.out.println(data);

        } catch (ArithmeticException e) {
            System.out.println("Exception handled");
            System.out.println(e);

        } finally {
            // This block always executes
            System.out.println("finally block is always executed");
        }

        System.out.println("continue the prog...");
    }
}