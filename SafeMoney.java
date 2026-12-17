public class SafeMoney {

    static class Billing {

        static long toPaise(String rupees) {
            String[] parts = rupees.split("\\.");

            long whole = Long.parseLong(parts[0]);
            long fraction = 0;

            if (parts.length > 1) {
                String decimal = parts[1];

                if (decimal.length() == 1) {
                    decimal += "0";
                }

                if (decimal.length() > 2) {
                    throw new IllegalArgumentException("Maximum two decimal places allowed");
                }

                fraction = Long.parseLong(decimal);
            }

            return whole * 100 + fraction;
        }

        static long applyDiscount(long paise, int percent) {
            if (percent < 0 || percent > 100) {
                throw new IllegalArgumentException("Invalid discount");
            }

            return (paise * (100 - percent) + 50) / 100;
        }

        static long addGst(long paise, int rate) {
            return paise + (paise * rate + 50) / 100;
        }

        static String format(long paise) {
            return String.format("Rs. %d.%02d", paise / 100, Math.abs(paise % 100));
        }
    }

    public static void main(String[] args) {

        long first = Billing.toPaise("0.10");
        long second = Billing.toPaise("0.20");

        System.out.println("0.10 + 0.20 = " +
                Billing.format(first + second));

        long item1 = Billing.toPaise("100.00");
        long item2 = Billing.toPaise("200.00");
        long item3 = Billing.toPaise("300.00");

        long total = item1 + item2 + item3;

        long discounted = Billing.applyDiscount(total, 12);
        long finalAmount = Billing.addGst(discounted, 18);

        System.out.println("Original amount: " + Billing.format(total));
        System.out.println("After discount: " + Billing.format(discounted));
        System.out.println("Final bill with GST: " + Billing.format(finalAmount));
    }
}