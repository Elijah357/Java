package Basics;

public class currency {
    public static void main(String[] args) {
        int items = 30;
        float costPerItem = 7.6f;
        float totalCost = items * costPerItem;
        String currency = "$";
        System.out.println("Number of items :" + items);
        System.out.println("Cost of each items :" + costPerItem);
        System.out.println(totalCost + currency);
    }
}
