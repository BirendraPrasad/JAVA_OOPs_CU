package Class_object;

class Vol_cyl {
    double radius;
    double height;

    // Method returning volume
    double volume() {

        return 3.14 * radius * radius * height;
    }
}

public class Volumn{
    public static void main(String[] args) {

        // Creating objects
        Vol_cyl c1 = new Vol_cyl();
        Vol_cyl c2 = new Vol_cyl();

        double vol;

        // Assign values to first object
        c1.radius = 5;
        c1.height = 8;

        // Assign values to second object
        c2.radius = 3;
        c2.height = 6;

        // Method call
        vol = c1.volume();
        System.out.println("Volume of cylinder 1: " + vol);

        vol = c2.volume();
        System.out.println("Volume of cylinder 2: " + vol);
    }
}
