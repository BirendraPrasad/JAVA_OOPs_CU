//package Inheritance;
//
//public class Bank_saving {
//// Parent class
//
//    double accno;
//    int bal;
//    String name;
//
//    // Parameterized constructor
//    Bank_saving(double acc_number, int balance, String Name) {
//        accno = acc_number;
//        bal = balance;
//        name = Name;
//    }
//
//    // Method to display details
//    void disp() {
//        System.out.println("Account Number: " + accno);
//        System.out.println("Balance: " + bal);
//        System.out.println("Name: " + name);
//    }
//}
//
//// Subclass
//class Loan extends Bank_saving {
//    double loan;
//
//    // Constructor using super() (constructor chaining)
//    Loan(double acc_number, int balance, String Name, double loan) {
//
//        super(acc_number, balance, Name); // call parent constructor
//        loan = LOAN;
//    }
//
//    // Overriding disp() method
//    @Override
//    void disp() {
//        super.disp(); // call parent method
//        System.out.println("Loan Amount: " + loan);
//    }
//}
//
//// Main class
//public class Main {
//    public static void main(String[] args) {
//
//        // Object of Bank_saving
//        Bank_saving b1 = new Bank_saving(101, 5000.0, "Alice");
//
//        // Object of Loan
//        Loan l1 = new Loan(102, 8000.0, "Bob", 20000.0);
//
//        System.out.println("Bank Saving Details:");
//        b1.disp();
//
//        System.out.println("\nLoan Details:");
//        l1.disp();
//    }
//}