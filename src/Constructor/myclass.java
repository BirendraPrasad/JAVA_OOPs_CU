package Constructor;

// ...................................... first Method .................................

// class vol_Cylinder {
//     double radius;
//     double height;
//
//     vol_Cylinder() {    // Constructor
//
//         System.out.println("Constructor is initiated:");
//         radius = 5;
//         height = 8;
//     }
//
//     void Disp() {
//         double volumn;
//         volumn = 3.14 * radius * radius * height;
//         System.out.println("Result of volumn of cylinder is:  " + volumn);
//     }
// }
//
//  class myclass{
//      public static void main(String[] args) {
//          vol_Cylinder ob = new vol_Cylinder();
//          ob.Disp();
//      }
//  }


// ..................................  Second Method...............................

  class vol_Cylinder {
      double radius;
      double height;

      vol_Cylinder() {    // Constructor

          System.out.println("Constructor is initiated:");
          radius = 5;
          height = 8;
      }


          double volumn(){

          return  (3.14 * radius * radius * height);
      }
  }

public class myclass{
    public static void main(String[] args) {
        vol_Cylinder ob1 = new vol_Cylinder();
        vol_Cylinder ob2 = new vol_Cylinder();

        double volum;

        volum=ob1.volumn();
        System.out.println("first volumn of cylinder is:  " + volum);

        volum=ob2.volumn();
        System.out.println("second volumn of cylinder is:  " + volum);

    }
}


