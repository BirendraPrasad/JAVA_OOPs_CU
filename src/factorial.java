import java.math.BigInteger;

public class factorial {


        // Function to calculate factorial
        public static BigInteger factorial(int n) {
            BigInteger fact = BigInteger.ONE;

            for (int i = 1; i <= n; i++) {
                fact = fact.multiply(BigInteger.valueOf(i));
            }

            return fact;
        }

        public static void main(String[] args) {
            for (int i = 1; i <= 500; i++) {
                System.out.println(i + "! = " + factorial(i));
            }
        }
    }