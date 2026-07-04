package Inheritance;

class Shap{
   public void Disp(){
        System.out.println("Method defined inside shap class- Default Shap");
    }
}
interface Triangle{
   public void Show();
}
interface Square{
 public void Show();
}

public class Area extends Shap implements Triangle,Square {

    public void Show() {
        System.out.println("Implementation of show() method defined in interface Triangle, Square");
    }

    public void DispArea() {
        System.out.println("Method defined inside Area class");
        System.out.println("Area of Tringle: 0.5*base*height");
        System.out.println("Area of Square: side*side");
    }


//    public class Hybrid {
        public static void main(String[] args) {
            Area a=new Area();
            System.out.println("Implementation of hybride inheritance in java");
            a.DispArea();
            a.Show();
            a.Disp();


        }
//    }
}