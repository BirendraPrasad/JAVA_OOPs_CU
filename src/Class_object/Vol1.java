package Class_object;

class V_cylinder {

    double radius;
    double height;

    // Method to calculate volume
    void volume() {
        System.out.println("Volume of cylinder is: ");
        System.out.println(3.14 * radius * radius * height);
    }
}

public class Vol1 {
    public static void main(String args[]) {

        // Creating objects
        V_cylinder vol_cyl1 = new V_cylinder();
        V_cylinder vol_cyl2 = new V_cylinder();

        // Assign values to first object
        vol_cyl1.radius = 5;
        vol_cyl1.height = 9;

        // Assign values to second object
        vol_cyl2.radius = 3;
        vol_cyl2.height = 6;

        // Call method
        vol_cyl1.volume();
        vol_cyl2.volume();
    }
}
