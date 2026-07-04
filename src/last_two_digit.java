import java.util.Scanner;

public class last_two_digit {
    public static void main(String[] args) {
        int x, y, i = 0;
        String z = "";
        Scanner s = new Scanner(System.in);

        System.out.print("Enter Year: ");
        x = s.nextInt();
        System.out.println("The Year you have entered: " + x);

        while(i < 2) {
            y = x % 10;      // Get the last digit
            z = y + "" + z;  // Prepend digit to string
            x = x / 10;      // Remove the last digit
            i++;
        }

        System.out.println("Last two digits: " + z);
    }
}