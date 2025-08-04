package Basics;

public class Laptop {
    String size = "Medium";
    String color = "Blue";
    String model = "Latitude E5270";
    String processor = "Core i5";
    String name = "Dell";

    void turnOn(){
        System.out.println("Laptop turned on.");
    }
    void turnOff (){
        System.out.println("Laptop turned off.");
    }

    public static void main(String[] args) {
        Laptop dellLaptop = new Laptop();
        System.out.println("----Laptop----");
        System.out.println("Color:  " + dellLaptop.color);
        System.out.println("Model:  " + dellLaptop.model);
        System.out.println("Processor:  " +dellLaptop.processor);
        System.out.println("Name:  " + dellLaptop.name);
        System.out.println("Size:  " + dellLaptop.size);
        dellLaptop.turnOn();
        dellLaptop.turnOff();


    }


}
