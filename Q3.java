class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        System.out.println("Vehicle Default Constructor");
    }

    Vehicle(String reg, String brand, double rent) {
        this.registrationNumber = reg;
        this.brand = brand;
        this.rentPerDay = rent;
        System.out.println("Vehicle Parameterized Constructor");
    }

    Vehicle(Vehicle v) {
        this(v.registrationNumber, v.brand, v.rentPerDay);
        System.out.println("Vehicle Copy Constructor");
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car Default Constructor");
    }

    Car(String reg, String brand, double rent,
        int seats, boolean ac) {

        super(reg, brand, rent);
        this.seats = seats;
        this.ac = ac;
        System.out.println("Car Parameterized Constructor");
    }

    Car(Car c) {
        super(c);
        this.seats = c.seats;
        this.ac = c.ac;
        System.out.println("Car Copy Constructor");
    }

    double calculateRent(int days) {
        double rent = rentPerDay * days;

        if (ac) {
            rent += rent * 0.10;
        }

        return rent;
    }

    void display() {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class Main {
    public static void main(String[] args) {

        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);

        System.out.println("\nPlaceholder:");
        Car c2 = new Car();

        System.out.println("\nCopied Car:");
        Car c3 = new Car(c1);

        System.out.println("\nCar Details:");
        c1.display();

        System.out.println("Rent for 5 days: " + c1.calculateRent(5));
    }
}

/*
When a Car is created, the Vehicle constructor runs first.
Reason: Java uses constructor chaining through super().
The parent class must be initialized before the child class.
*/