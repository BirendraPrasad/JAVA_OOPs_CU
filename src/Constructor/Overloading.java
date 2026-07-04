package Constructor;

class Overloading {
    double radius, height;

//    Overloading() {
//        radius = 0;
//        height = 0;
//    }

    Overloading(double r, double h) {
        radius = r;
        height = h;
    }

    Overloading() {
        radius = -1;
        height = -1;
    }
    Overloading(double length) {
        radius = height = length;
    }

    void display() {
        System.out.println("Radius: " + radius + " Height: " + height);
    }

    public static void main(String[] args) {
        Overloading c1 = new Overloading();
        Overloading c2 = new Overloading(10, 20);
        Overloading c3 = new Overloading(5);

        c1.display();
        c2.display();
        c3.display();
    }
}