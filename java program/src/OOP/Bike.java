package OOP;

public class Bike extends Vehicle{
    int dailyRentalCost = 100;



    String type () {
        return "Cruiser";
    }
    String getBikeColor () {
        return "Blue";
    }

    @Override
    void calculateRentalCost () {
        System.out.println("Total cost of Rent : " + dailyRentalCost * days);
    }

}
