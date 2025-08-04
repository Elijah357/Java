package Basics;

public class Numbers {
    int y = 40;

    void clarity() {
        if (y % 2 == 0) {
            System.out.println( y + " is an even number");
        }
        else {
            System.out.println( y + " is an odd number");
        }
    }
    public static void main(String[] args) {
        Numbers numbers = new Numbers();
        numbers.clarity();
    }
}