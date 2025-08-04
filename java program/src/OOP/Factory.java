package OOP;

public class Factory {

    static Shape create(String shapeName){
        if (shapeName.equals("circle")){
            return new Circle();
        }
        else if (shapeName.equals("rectangle")) {
            return new Rectangle();
        }
        else {
            System.out.println("Shape not avaialble");
        }
        return null;
    }
}
