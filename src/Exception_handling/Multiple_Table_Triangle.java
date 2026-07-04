package Exception_handling;

import java.util.Scanner;

public class Multiple_Table_Triangle {
    public static void main(String[] args) {
     int n , i,j;
        Scanner ob=new Scanner(System.in);

        try {
            System.out.print("Enter value of n: ");
            n=ob.nextInt();
            System.out.println("\nMultiplication table");

           for (i=1; i<=n;i++)
           {
               for (j=1;j<=i;j++)
               {
                   System.out.printf("%4d",i*j);
               }
               System.out.println(" ");
           }

        }
        catch (Exception e){
            System.out.println("invalid input!");
        }
    }
}
