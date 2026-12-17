public class CalculatorDemo {

    static class Calculator {

        int add(int a, int b) {
            System.out.println("Two int overload");
            return a + b;
        }

        double add(double a, double b) {
            System.out.println("Two double overload");
            return a + b;
        }

        double add(int a, double b) {
            System.out.println("int and double overload");
            return a + b;
        }

        int add(int a, int b, int c) {
            System.out.println("Three int overload");
            return a + b + c;
        }

        int add(int... values) {
            System.out.println("Varargs overload");

            int total = 0;

            for (int value : values) {
                total += value;
            }

            return total;
        }

        double area(double radius) {
            System.out.println("Circle area");
            return Math.PI * radius * radius;
        }

        double area(double length, double width) {
            System.out.println("Rectangle area");
            return length * width;
        }

        double area(double base, double height, boolean triangle) {
            System.out.println("Triangle area");
            return 0.5 * base * height;
        }
    }

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        System.out.println(calculator.add(5, 10));
        System.out.println(calculator.add(5.5, 10.5));
        System.out.println(calculator.add(5, 10.5));
        System.out.println(calculator.add(1, 2, 3));
        System.out.println(calculator.add(1, 2, 3, 4, 5));

        // add(5, 10L) selects add(int, double).
        System.out.println(calculator.add(5, 10L));

        // add('a', 1) selects add(int, int) through char-to-int widening.
        System.out.println(calculator.add('a', 1));

        // add() selects the varargs overload.
        System.out.println(calculator.add());

        System.out.println("Circle: " + calculator.area(5));
        System.out.println("Rectangle: " + calculator.area(5, 4));
        System.out.println("Triangle: " + calculator.area(5, 4, true));
    }
}