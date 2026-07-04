package Exception_handling;

class MyException extends Exception {
    private int detail;

    MyException(int a) {
        detail = a;
    }

    public String toString() {
        return "MyException[" + detail + "]";
    }
}

public class ExceptionDemo {

    static void compute(int a) throws MyException {

        System.out.println("Called compute(" + a + ")");

        if (a > 10)
            throw new MyException(a);

        System.out.println("Normal exit");
    }

    public static void main(String args[]) {

        try {
            compute(1);
            compute(200);
        }
        catch (MyException e) {
            System.out.println("Caught " + e);
        }

        try {
            compute(100);
            compute(200);
        }
        catch (MyException e) {
            System.out.println("Caught " + e);
        }
    }
}


