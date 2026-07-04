
// Display the squre roots of 50 to 5 with a specific break as value '5' .

package Statement;

public class whileLoopBackward {
    public static void main(String[] args) {
        double num = 50;
        double num1 = 0;

        while (num >= 5)
        {
            num1 = Math.sqrt(num);
            System.out.printf("\n The square roots of % 2f is % 2f: ", num,num1);
            num -=5; // Decreasing num by 5
        }
    }
}
