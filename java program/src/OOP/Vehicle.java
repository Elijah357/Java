package OOP;

public class Vehicle {
    String make = "Tesla";
    int year = 2024;
    int model = 3;
    int days = 5;
    private int dailyRentalCost = 200;



    void calculateRentalCost () {
        System.out.println(dailyRentalCost * days);
    }





}
