package OOP;

public class Truck extends Vehicle{
    int dailyRentalCost = 200;
    int length = 230;
    int weight = 7500;


    void cargoCapacity () {
        System.out.println("Cargo Capacity is :  5");
    }

    @Override
    void calculateRentalCost() {
        System.out.println("Total Rental Cost  : " + dailyRentalCost * days);
    }
}
