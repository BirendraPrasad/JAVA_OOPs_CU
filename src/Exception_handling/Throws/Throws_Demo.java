package Exception_handling.Throws;

public class Throws_Demo {
    static void throwOne() throws IllegalAccessException{
        System.out.println("inside ThrowOne");
        throw new IllegalAccessException("demo");
    }

    public static void main(String[] args) {
        try {
            throwOne();
        }
        catch (IllegalAccessException e)
        {
            System.out.println("caught" +e);
        }
    }
}
