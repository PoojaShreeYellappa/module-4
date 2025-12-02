// Base class
class Shape {
    void displayShape() {
        System.out.println("This is a shape.");
    }
}

// Circle subclass
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return 3.14159 * radius * radius; // using approximate PI
    }

    @Override
    void displayShape() {
        System.out.println("This is a circle.");
    }
}

// Rectangle subclass
class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    double area() {
        return length * width;
    }

    @Override
    void displayShape() {
        System.out.println("This is a rectangle.");
    }
}

// Main class
public class ShapeTest {
    public static void main(String[] args) {
        // Create a Circle object
        Circle circle = new Circle(5); // radius = 5
        circle.displayShape();
        System.out.println("Area of circle: " + circle.area());

        System.out.println(); // empty line

        // Create a Rectangle object
        Rectangle rectangle = new Rectangle(4, 6); // length = 4, width = 6
        rectangle.displayShape();
        System.out.println("Area of rectangle: " + rectangle.area());
    }
}
