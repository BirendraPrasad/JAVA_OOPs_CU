package Operators;

public class swap_three {
//    public static void main(String[] args) {
//        int a =100;
//        int b =120;
//        int c =150;
//
//        System.out.println("Your value: ");
//        System.out.println("a="+a + "b="+b);
////        System.out.println("b="+b);
//
//        b= b+a;
//        a=b-a;
//        b=b-a;
//
//        System.out.println("Swapping value: ");
//        System.out.println("a="+a  + "b="+b);
//
//        int x = 5;
//         int y =++x;
//        System.out.println("x="+x);
//        System.out.println("y="+y);
//        y = x++;
//        System.out.println("x="+x);
//        System.out.println("y="+y);
//    }
//}

//public class SwapThree {
    public static void main(String[] args) {

        int a = 100;
        int b = 120;
        int c = 150;

        System.out.println("Before swapping:");
        System.out.println("a = " + a + ", b = " + b + ", c = " + c);

        // Swap a and b
        a = a + b;
        b = a - b;
        a = a - b;

        // Swap b and c
        b = b + c;
        c = b - c;
        b = b - c;

        // Swap a and c
        a = a + c;
        c = a - c;
        a = a - c;

        System.out.println("After swapping:");
        System.out.println("a = " + a + ", b = " + b + ", c = " + c);
    }
}