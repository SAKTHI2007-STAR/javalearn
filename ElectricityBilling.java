public class ElectricityBilling {

    static class Consumer {
        static double pricePerUnit = 5.50;

        int consumerNumber;
        double units;

        Consumer(int consumerNumber, double units) {
            this.consumerNumber = consumerNumber;
            this.units = units;
        }

        void displayBill() {
            System.out.println("Consumer Number: " + consumerNumber);
            System.out.println("Units Consumed: " + units);
            System.out.println("Price Per Unit: Rs. " + pricePerUnit);
            System.out.println("Bill Amount: Rs. " +
                    calculateBill(units));
            System.out.println();
        }

        static void changeRate(double rate) {
            pricePerUnit = rate;
        }

        static double calculateBill(double units) {
            return units * pricePerUnit;
        }
    }

    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 150);

        System.out.println("Before Rate Change:");

        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        Consumer.changeRate(7.00);

        System.out.println("After Rate Change:");

        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        System.out.println("Bill for 50 units: Rs. " +
                Consumer.calculateBill(50));
    }
}