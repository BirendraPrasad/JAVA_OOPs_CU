package Exception_handling.Finally;

public class FinalTry {
        // final variable cannot be reassigned
        final int x = 18;

        void display() {
            // Printing the value instead of changing it
            System.out.println("Value of x: " + x);
//            x = 55;
        }

        public static void main(String[] args) {
            FinalTry obj = new FinalTry();
            obj.display();
        }
    }
