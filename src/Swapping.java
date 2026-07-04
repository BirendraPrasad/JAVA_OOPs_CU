public class Swapping {
    public static void main(String[] args) {
        int a =10;
        int b =20;

        System.out.println("Your value: ");
        System.out.println("a="+a + "b="+b);
//        System.out.println("b="+b);

        b= b+a;
        a=b-a;
        b=b-a;

        System.out.println("Swapping value: ");
        System.out.println("a="+a  + "b="+b);
    }
}
