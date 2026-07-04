package Exception_handling;

//  (With Superclass Exception)

public class Human {

    public void display() throws RuntimeException {
        System.out.println("I am a Human Being");
    }

    public static void main(String[] args) {
        // Human h = new Human();
        Male m1 = new Male();
        Female f1 = new Female();


        // h.display();
        m1.display();
        f1.display();
    }
}


class Male extends Human {

    // Valid Override
    public void display() throws ArithmeticException { // Override
        System.out.println("I am Male");
    }
}

class Female extends Human {

    // Valid Override
    public void display() throws ArithmeticException {
        System.out.println("I am Female");
    }

}



//    public static void main(String[] args) {
//
//        Male m1 = new Male();
//        Female f1 = new Female();
//
//        m1.display();
//        f1.display();
//    }

