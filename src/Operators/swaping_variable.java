package Operators;

public class swaping_variable {

    // Using temporary variable

    public static void swapWithTemp(int a, int b) {
        int temp = a;
        a = b;
        b = temp;

       // System.out.println("After swap (with temp): a = " + a + ", b = " + b);
        System.out.println("After swap (with temp): ");
        System.out.printf("%d %d", a,b);
    }

    // Without using temporary variable
    public static void swapWithoutTemp(int a, int b) {
//        a = a + b;
//        b = a - b;
//        a = a - b;

        b = b + a;
        a = b - a;
        b = b - a;

        System.out.println(" ");

       // System.out.println("After swap (without temp): a = " + a + ", b = " + b);
        System.out.println("After swap (without temp):");

        System.out.printf("%d %d", a,b);
        System.out.println(" ");


    }

    public static void main(String[] args) {
        int a = 10, b = 20;

       // System.out.println("Before swapping: a = " + a + ", b = " + b);
        System.out.println("Before swapping:");
        System.out.printf("%d %d", a,b);
        System.out.println(" ");

        swapWithTemp(a, b);
        swapWithoutTemp(a, b);

        // Original values remain unchanged
       // System.out.println("After method calls (original values): a = " + a + ", b = " + b);
        System.out.println("After method calls (original values):");
        System.out.printf("%d %d", a,b);
        System.out.println(" ");


    }
}
