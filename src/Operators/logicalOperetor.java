package Operators;

public class logicalOperetor {
    public static void main(String[] args) {
        boolean  x=true;
        boolean  y=false;
        boolean  z=true;
        System.out.println("Logical operator evaluation");
        System.out.println("x && y =" +(x && y));
        System.out.println("x || y= " +(x || y));
        System.out.println("!(x && y) =" + !(x && y));
        System.out.println("z && y =" + (z && y));
        System.out.println("x && z =" + (x && z));
        System.out.println("x || z =" + (x || z));
        System.out.println("!(x || z) =" + !(x || z));

    }
}
