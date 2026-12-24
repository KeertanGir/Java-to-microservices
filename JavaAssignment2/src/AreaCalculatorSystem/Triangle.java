package AreaCalculatorSystem;

public class Triangle extends Shape{

    double base;
    double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double calculateArea() {
        return (base * height) * 1/2;
    }
}
