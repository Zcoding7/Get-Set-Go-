class Shape {
    public double getArea() {
        return 0;
    }
}
class Triangle extends Shape {
    private double base;
    private double height;
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    public double getArea() {
        return 0.5 * base * height;
    }
}
class Square extends Shape {
    private double side;
    public Square(double side) {
        this.side = side;
    }
    @Override
    public double getArea() {
        return side * side;
    }
}
public class Main {
    public static void main(String[] args) {
        Shape[] shape = new Shape[2];
        shape[0] = new Triangle(5, 10);
        shape[1] = new Square(4);
        System.out.println("Area of Triangle: " + shape[0].getArea());
        System.out.println("Area of Square: " + shape[1].getArea());
    }
}