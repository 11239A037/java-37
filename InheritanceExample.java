    class Vehicle {
        protected String brand;

        public Vehicle(String brand) {
            this.brand = brand;
        }

        public void honk() {
            System.out.println("Honk honk!");
        }
    }

    class Car extends Vehicle {
        private String model;

        public Car(String brand, String model) {
            super(brand);
            this.model = model;
        }

        public void display() {
            System.out.println("Brand: " + brand + ", Model: " + model);
        }
    }

    public class InheritanceExample {
        public static void main(String[] args) {
            Car car = new Car("Toyota", "Corolla");
            car.honk();
            car.display();
        }
    }
