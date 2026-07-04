package Operators;

public class prefix {
    public static void main(String[] args) {
        int x = 5;
         int y =++x;
        System.out.println("x="+x);
        System.out.println("y="+y);

        y = x++;

        System.out.println("x="+x);
        System.out.println("y="+y);
    }
}
