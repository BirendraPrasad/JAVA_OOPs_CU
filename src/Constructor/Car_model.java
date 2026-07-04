package Constructor;

public class Car_model {

        String type;
        double price;

        // Parameterized constructor
        Car_model(String carType, double carPrice) {
            type = carType;
            price = carPrice;
        }

        // Method to display car details
        void display() {
            System.out.println("Car Type: " + type + " Price: ₹ " + price);
        }

        public static void main(String[] args) {

            Car_model verna = new Car_model("verna ,", 1200000);
            Car_model suv = new Car_model("SUV ,", 1800000);
            Car_model TharRoxx = new Car_model("TharRoxx ,", 8000000);

            verna.display();
            suv.display();
            TharRoxx.display();
        }
    }
