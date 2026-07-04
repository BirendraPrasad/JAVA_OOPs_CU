package Nested;

 class nested_class {
    int number=150;

    // inner class

    private class inner_cls{
        public void Disp()
        {
            System.out.println("Inner class: "+number);
        }
    }
    void acess_iner()
    {
        inner_cls inr= new inner_cls();
        inr.Disp();
    }
}
public class myNested_class {
    public static void main(String[] args) {

        nested_class outr = new nested_class();

        // invoked outer class method
        outr.acess_iner();
    }
}
