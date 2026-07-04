package Exception_handling;

//import java.io.*;

import java.io.*;

class Human_1 {

    public void display() throws IOException {
        System.out.println("I am a Human Being");
    }
}

class Male_1 extends Human_1 {

    public void display() throws IOException {
        System.out.println("I am Male");
    }
}

class Female_1 extends Human_1 {

    public void display() throws IOException {
        System.out.println("I am Female");
    }
}

class Main {

    public static void main(String[] args) throws IOException {

        Male_1 m1 = new Male_1();
        Female_1 f1 = new Female_1();

        m1.display();
        f1.display();
    }
}
//public class Human_1 {
//}
