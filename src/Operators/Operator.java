package Operators;

public class Operator {
    public static void main(String[] args) {
      // 1
        int x=25;
        int y=15;
        int z=3;
// 2.
        System.out.println("x="+x);
        System.out.println("y="+y);
        System.out.println("z="+z);

        //3.
         x++;
        System.out.println("x="+x);

        //4.
        y+=x;
        z+=x;
        System.out.println("x="+y);
        System.out.println("z="+z);

        // 5
        System.out.println("ln After the operator");
        System.out.println("x="+x);
        System.out.println("y="+y);
        System.out.println("z="+z);

        //6.
//        System.out.println("question 6");

        x--;
        System.out.println("x="+x);

        //7

        y*=x;
        System.out.println("y="+y);


        //8
        z= z%x;
        System.out.println("z="+z);

        //9
        System.out.println("\n Final value ");
        System.out.println("x="+x);
        System.out.println("y="+y);
        System.out.println("z="+z);

    }
}
