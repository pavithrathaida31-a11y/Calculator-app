package Assessment;

public class Car {



        String brand;

        public Car() {
            brand = "BMW";
        }

        public Car(String brand) {
            this.brand = brand;
        }

        void display() {
            System.out.println("Brand: " + brand);
        }
        public static void main(String[] args) {
            Car c1 = new Car();
            Car c2 = new Car("Audi");
            c1.display();
            c2.display();
        }
    }




