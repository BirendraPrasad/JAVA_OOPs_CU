package Class_object;

class Volume_cylinder {  // pi*R*R*H   == pi, Radius, height
    double radius;
    double height;

    double volumn()
    {
        return(3.14*radius*radius*height);
    }
    void  takeinfo(double r, double h) //  Methods with Parameters
    {
        radius= r;
        height= h;
    }
}

  public  class volumn_1{
    public static void main(String[] args) {
        Volume_cylinder ob1= new Volume_cylinder();
        Volume_cylinder ob2= new Volume_cylinder();

        double vol;

        ob1.takeinfo(2,4);

       ob2.takeinfo(3,3);

        vol = ob1.volumn();
        System.out.println("First Volumn of a cylinder is:  " +vol);

       vol = ob2.volumn();
       System.out.println("Second Volumn of a cylinder is:  "  +vol);
    }
}
