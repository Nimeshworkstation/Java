abstract class Shape {

    String color;

    public Shape(String color) {
        this.color = color;
    }

    public abstract double Area();

    public abstract String toString();

    public abstract String getColor();

}

class Circle extends Shape {
    double radius;

    public Circle(int radius, String Color) {
        super(Color);
        this.radius = radius;
    }

    public double Area() {
        return radius * radius;
    }

    public String getColor() {
        return color;
    }

    public String toString() {

        return " The color of Circle is " + getColor() + " and the area of Circle is " + Area();
    }

}

// class Rectangle extends Shape {
// double length;
// double width;

// }

public class AbstractClassOne {
    public static void main(String[] args) {

        Circle c1 = new Circle(5, "Green");
        System.out.println(c1.toString());

    }

}
