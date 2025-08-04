public class Car {
    String color = "Blue";
    String size =  "large";
    String type = "Nissan";


    Car getCar() {
        return new Car();
    }


    String getCarColor() {
        return "Blue";
    }


    public static void main(String[] args) {
        Car nissanCar = new Car();
        System.out.println("-----Nissan Car -------");
        System.out.println(nissanCar.color);
        System.out.println(nissanCar.size);
        System.out.println(nissanCar.type);

        Car benzCar = new Car();
        System.out.println("----Benz Car----");
        System.out.println(benzCar.color);
        System.out.println(benzCar.size);
        System.out.println(benzCar.type);
        System.out.println();


    }

}
