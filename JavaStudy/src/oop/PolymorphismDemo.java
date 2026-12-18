package oop;

class Shape {
    double area() {
        return 0;
    }
}

class Rectangle extends Shape {
    private final double width;
    private final double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

public class PolymorphismDemo {
    public static void main(String[] args) {
        Shape[] shapes = {new Rectangle(4, 5), new Circle(3)};
        for (Shape shape : shapes) {
            System.out.printf("面积：%.2f%n", shape.area());
        }
    }
}
