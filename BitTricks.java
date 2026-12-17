public class BitTricks {

    static void swap(int a, int b) {
        System.out.println("Before swap: a = " + a + ", b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After swap: a = " + a + ", b = " + b);
    }

    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    static int countSetBits(int n) {
        int count = 0;

        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;
    }

    static boolean isOdd(int n) {
        return (n & 1) != 0;
    }

    static int multiplyBy8(int n) {
        return n << 3;
    }

    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        swap(10, 20);

        int[] values = {1, 2, 3, 4, 8, 15};

        for (int n : values) {
            System.out.println("\nNumber: " + n);
            System.out.println("Power of two: " + isPowerOfTwo(n));
            System.out.println("Set bits: " + countSetBits(n));
            System.out.println("Odd: " + isOdd(n));
            System.out.println("Multiply by 8: " + multiplyBy8(n));
            System.out.println("Divide by 4: " + divideBy4(n));
        }

        int negative = -8;

        System.out.println("\nNegative number: " + negative);
        System.out.println("Right shift >> : " + (negative >> 2));
        System.out.println("Unsigned shift >>> : " + (negative >>> 2));
    }
}