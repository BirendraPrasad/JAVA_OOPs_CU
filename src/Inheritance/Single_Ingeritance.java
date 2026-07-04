package Inheritance;

class A {
    void Disp() {
        System.out.println("Class A");
    }
}

class B extends A {
    void Show() {
        System.out.println("Class B");
    }
}
public class Single_Ingeritance {
    public static void main(String[] args) {
        B ob=new B();
        ob.Disp();
        ob.Show();
    }
}
