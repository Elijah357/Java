package OOP;

public interface Shape {
    double calculateArea();
    default int version (){
        return 0;
    }
}
