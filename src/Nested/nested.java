package Nested;

public class nested {
    int number=10;

    public void acess_iner() {
    }

    // inner class

    private class inner{
        public void Disp()
        {
            System.out.println("Inner class: "+number);
        }
    }
    void access_inner()
    {
        inner inr= new inner();
        inr.Disp();
    }
}

