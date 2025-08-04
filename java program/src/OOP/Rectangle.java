package OOP;

public class Rectangle implements Shape {

    double breadth = 2;

    double height = 3;
    @Override
    public double calculateArea() {
        return breadth * height;
    }
}
