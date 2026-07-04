//package Constructor;
//
// class Parameter {
//    double radius;
//    double height;
//
//    Parameter(double r, double h) {    // Constructor
//
//        System.out.println("Constructor is initiated:");
//        radius = r;
//        height = h;
//    }
//
//
//    double volumn(){
//
//        return  (3.14 * radius * radius * height);
//    }
//}
//
//public class my_constuctor_class{
//    public static void main(String[] args) {
//        Parameter ob1 = new Parameter(20,10);
//        Parameter ob2 = new Parameter(15,12);
//
//        double volum;
//
//        volum=ob1.volumn();
//        System.out.println("first volumn of cylinder is:  " + volum);
//
//        volum=ob2.volumn();
//        System.out.println("second volumn of cylinder is:  " + volum);
//
//    }
//}
//
//
//


package Constructor;

class Parameter {
    double radius;
    double height;

    Parameter(double r, double h) {    // Constructor

        System.out.println("Constructor is initiated:");
        radius = r;
        height = h;
    }


    void disp(){
        double volumn;

        volumn= 3.14 * radius * radius * height;
        System.out.println("result:  " + volumn);

    }
}

public class my_constuctor_class{
    public static void main(String[] args) {
        Parameter ob1 = new Parameter(20,10);
//        Parameter ob2 = new Parameter(15,12);

        ob1.disp();
//        ob2.disp();



    }
}



