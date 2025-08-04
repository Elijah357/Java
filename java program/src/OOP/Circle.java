package OOP;
import static java.lang.Math.PI;

public class Circle implements Shape {

    double radius = 5.0;
    double pi = Math.PI;




    @Override
    public double calculateArea() {
        return pi * radius * radius;
    }
}
