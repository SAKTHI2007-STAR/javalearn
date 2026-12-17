abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class Main {
    public static void main(String[] args) {

        Shape[] shapes = {
            new Circle(5),
            new Rectangle(10, 5),
            new Triangle(8, 6)
        };

        Shape largest = shapes[0];

        for (Shape s : shapes) {
            System.out.println(s.name + " Area: " + s.area());

            if (s.area() > largest.area()) {
                largest = s;
            }
        }

        System.out.println("\nLargest Shape: " + largest.name);
        System.out.println("Largest Area: " + largest.area());
    }
}

/*
Shape is abstract because it represents a general concept.
It should not be created directly without meaningful area data.
Each child class provides its own area() implementation.
*/