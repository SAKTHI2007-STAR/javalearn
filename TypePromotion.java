public class TypePromotion {

    static void showType(Object value) {
        System.out.println(value + " : " + value.getClass().getSimpleName());
    }

    public static void main(String[] args) {

        byte a = 10;
        byte b = 20;

        showType(a + b);

        char letter = 'A';
        int number = 10;

        showType(letter + number);

        int x = 5;
        x *= 2.5;

        System.out.println("Compound assignment result: " + x);
        System.out.println("Type of x: int");

        int first = 5;
        int second = 2;

        showType(first / second);
        showType((double) first / second);

        int largeNumber = 16777217;
        float converted = largeNumber;

        System.out.println("Original int: " + largeNumber);
        System.out.println("Converted float: " + converted);

        showType(converted);
    }
}