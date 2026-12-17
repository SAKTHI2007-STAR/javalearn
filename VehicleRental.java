public class VehicleRental {

    static class Vehicle {
        static int totalVehicles = 0;

        String registrationNumber;
        String vehicleType;

        Vehicle(String registrationNumber, String vehicleType) {
            this.registrationNumber = registrationNumber;
            this.vehicleType = vehicleType;
            totalVehicles++;
        }

        void display() {
            System.out.println("Registration Number: " +
                    registrationNumber);
            System.out.println("Vehicle Type: " + vehicleType);
            System.out.println();
        }

        static boolean compareCategory(Vehicle v1, Vehicle v2) {
            return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
        }

        static void displayTotalVehicles() {
            System.out.println("Total Vehicles: " + totalVehicles);
        }
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD2345", "Bike");
        Vehicle v3 = new Vehicle("TN03EF3456", "Car");
        Vehicle v4 = new Vehicle("TN04GH4567", "Van");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        Vehicle.displayTotalVehicles();

        System.out.println("V1 and V3 same category: " +
                Vehicle.compareCategory(v1, v3));

        System.out.println("V1 and V2 same category: " +
                Vehicle.compareCategory(v1, v2));
    }
}