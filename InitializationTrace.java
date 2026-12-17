public class InitializationTrace {

    static class Vehicle {
        static {
            System.out.println("Vehicle static block");
        }

        {
            System.out.println("Vehicle instance block");
        }

        Vehicle(String type) {
            System.out.println("Vehicle constructor: " + type);

            // This calls the overridden Car method before Car fields initialize.
            describe();
        }

        void describe() {
            System.out.println("Vehicle description");
        }
    }

    static class Car extends Vehicle {
        static {
            System.out.println("Car static block");
        }

        int wheels = 4;

        {
            System.out.println("Car instance block");
        }

        Car() {
            this(4);
            System.out.println("Car no-arg constructor");
        }

        Car(int wheels) {
            super("Generic");
            this.wheels = wheels;
            System.out.println("Car parameterized constructor");
        }

        @Override
        void describe() {
            System.out.println("Car wheels during constructor call: " + wheels);
        }
    }

    // Refactored version: the parent constructor does not call an overridable method.
    static class SafeVehicle {
        SafeVehicle() {
            System.out.println("SafeVehicle constructor");
        }

        void describe() {
            System.out.println("SafeVehicle description");
        }
    }

    static class SafeCar extends SafeVehicle {
        int wheels = 4;

        SafeCar() {
            super();
            System.out.println("SafeCar constructor");
        }

        @Override
        void describe() {
            System.out.println("SafeCar wheels: " + wheels);
        }
    }

    public static void main(String[] args) {

        System.out.println("First Car:");
        Car first = new Car();

        System.out.println("\nSecond Car:");
        Car second = new Car();

        System.out.println("\nCalling describe after construction:");
        first.describe();

        System.out.println("\nRefactored version:");
        SafeCar safe = new SafeCar();
        safe.describe();
    }
}