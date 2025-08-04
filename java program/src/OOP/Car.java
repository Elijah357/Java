package OOP;

public class Car extends Vehicle{
    int dailyRentalCost = 150;


    String getCarColor () {
        return "Blue";
    }


    @Override
    void calculateRentalCost () {
        System.out.println("Total Rental cost  : " + dailyRentalCost * days);
    }
}
