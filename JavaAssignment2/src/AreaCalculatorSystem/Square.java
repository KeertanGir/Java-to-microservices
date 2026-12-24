package AreaCalculatorSystem;

public class Square extends Shape{

    double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    double calculateArea() {
        return side * side;
    }
}
