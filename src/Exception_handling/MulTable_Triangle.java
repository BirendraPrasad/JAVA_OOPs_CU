package Exception_handling;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MulTable_Triangle {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n;
        System.out.println("Enter the value of n");

        try {
            // Reads the input and converts it to an integer
            n = Integer.parseInt(br.readLine());
        } catch (Exception e) {
            // Exception handling for non-integer inputs
            System.out.println("An error occurred");
            return;
        }

        int i, j;
        System.out.println("The table in triangular form is");
//        for (i = 1; i <= n; i++)
//        {
//            System.out.printf("%2d",i);
//        }

        // Loop to print the multiplication table
        for (i = 1; i <= n; i++)
        {
            for (j = 1; j <= i; j++) {
                // Multiplies the row index by the column index
                System.out.printf("%2d ", i * j);
            }
            System.out.println();
        }
    }
}
