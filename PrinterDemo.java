public class PrinterDemo {

    static class Printer {

        void print(int value) {
            System.out.println("int: " + value);
        }

        void print(long value) {
            System.out.println("long: " + value);
        }

        void print(double value) {
            System.out.println("double: " + value);
        }

        void print(char value) {
            System.out.println("char: " + value);
        }

        void print(String value) {
            System.out.println("String: " + value);
        }

        void print(int[] values) {
            System.out.println("int array:");

            for (int value : values) {
                System.out.print(value + " ");
            }

            System.out.println();
        }

        void print(Object value) {
            System.out.println("Object: " + value);
        }

        void print(String... values) {
            System.out.println("String varargs:");

            for (String value : values) {
                System.out.print(value + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Printer printer = new Printer();

        printer.print(10);
        printer.print(100L);
        printer.print(12.5);
        printer.print('A');
        printer.print("Hello");
        printer.print(new int[]{1, 2, 3});

        // short widens to int.
        short s = 5;
        printer.print(s);

        // byte widens to int.
        byte b = 10;
        printer.print(b);

        // float widens to double.
        float f = 12.5f;
        printer.print(f);

        // Integer is unboxed to int.
        Integer number = 50;
        printer.print(number);

        // Character is unboxed to char.
        Character letter = 'B';
        printer.print(letter);

        // Explicit String cast selects print(String).
        printer.print((String) null);

        // Explicit Object cast selects print(Object).
        printer.print((Object) null);

        // Two strings select the String varargs overload.
        printer.print("a", "b");

        // A String array selects the String varargs overload as well.
        printer.print(new String[]{"a", "b"});

        /*
         * print(null) without a cast is ambiguous because String
         * and String[] are both possible, unrelated reference types.
         */
    }
}