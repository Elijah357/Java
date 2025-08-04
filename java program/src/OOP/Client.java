package OOP;

public class Client {


    public static void main(String[] args) {
        Shape shape = Factory.create("circle");
        System.out.println(shape.calculateArea());
    }
}
