package OOP;

public class Triangle implements Shape{

    double base = 3.0;

    double height = 4.0;


    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}
