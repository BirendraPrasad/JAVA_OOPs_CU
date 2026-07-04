import java.util.Scanner;

public class swap_number {

    public static void main(String args[]) {
        int x, y, temp;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        x = sc.nextInt();

        System.out.print("Enter the second number: ");
        y = sc.nextInt();

        // Swapping logic
        temp = x;
        x = y;
        y = temp;

        System.out.println("***After Swapping Operation***");
        System.out.println("First number: " + x);
        System.out.println("Second number: " + y);

        sc.close();
    }
}
