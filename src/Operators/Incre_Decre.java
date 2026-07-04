package Operators;

public class Incre_Decre {
    public static void main(String[] args) {
        int a=5, b=10, c=15, d;

        d = a++ + --b - ++c;
        System.out.println("After first: a="+a +",b="+b+", c="+c+",d="+d);

        d= --a + b-- + c++;
        System.out.println("After second: a="+a +",b="+b+", c="+c+",d="+d);

        d= ++a - b++ - --c;
        System.out.println("After third: a="+a +",b="+b+", c="+c+",d="+d);

        d= a-- + ++b + c--;
        System.out.println("After fouth : a="+a +",b="+b+", c="+c+",d="+d);
       // d= a-- + ++b + c--;

    }
}
