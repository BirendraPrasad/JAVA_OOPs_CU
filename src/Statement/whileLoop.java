 // Write a program to sum 1 to 100: counter- controoled loop (forward)

package Statement;

public class whileLoop {
    public static void main(String[] args) {
        int sum = 0, count= 1;
        while (count<=100)
        {
            sum+=count;
          //  System.out.println("sum:" +sum);
            count++;
            System.out.println("sum of 1 to 100 is: " +sum);
        }
    }
}
