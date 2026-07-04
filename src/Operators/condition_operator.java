package Operators;

public class condition_operator {
        public static void main(String[] args) {

            int a, b;

            a = 20;

            // First ternary operator
            b = (a == 1) ? 10 : 30;
            System.out.println("Value of b is : " + b);

            // Increment operations
            a++;
            ++a;

            // Decrement operations
            b--;
            --b;

            // Second ternary operator
            b = (a == 20) ? 40 : 30;

            System.out.println("Value of a is : " + a);
            System.out.println("Value of b is : " + b);
        }
    }

