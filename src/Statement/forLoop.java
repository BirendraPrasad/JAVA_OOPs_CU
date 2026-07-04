package Statement;

// Display the sum of integers  of specified starting and ending values with an increment

public class forLoop {
    public static void main(String[] args) {
        int init = 30, sum = 0, end = 300, incr =15 ;

        for (init = 30; init<=end; init+=incr)
        {
            sum+= init;
            System.out.println("result is: " +sum);
        }
    }
}
