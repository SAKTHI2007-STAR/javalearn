import java.util.Arrays;

public class ImmutableBooking {

    static class Booking {
        private final String guestName;
        private final int roomNumber;
        private final String[] services;

        Booking(String guestName, int roomNumber, String[] services) {
            this.guestName = guestName;
            this.roomNumber = roomNumber;
            this.services = Arrays.copyOf(services, services.length);
        }

        Booking(Booking other) {
            this(other.guestName, other.roomNumber, other.services);
        }

        String getGuestName() {
            return guestName;
        }

        int getRoomNumber() {
            return roomNumber;
        }

        String[] getServices() {
            return Arrays.copyOf(services, services.length);
        }

        void display() {
            System.out.println("Guest: " + guestName);
            System.out.println("Room: " + roomNumber);
            System.out.println("Services: " + Arrays.toString(services));
        }
    }

    public static void main(String[] args) {

        String[] services = {"Spa", "Breakfast", "WiFi"};

        Booking booking = new Booking("Arun", 205, services);

        services[0] = "Changed Service";

        String[] returnedServices = booking.getServices();
        returnedServices[1] = "Changed Breakfast";

        Booking copy = new Booking(booking);

        System.out.println("Original booking:");
        booking.display();

        System.out.println("\nCopied booking:");
        copy.display();
    }
}