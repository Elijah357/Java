package Basics;

import java.util.Random;
import java.util.Scanner;

public class Flow {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("----INPUT ANY NUMBER----");
        int input = scan.nextInt();
        System.out.println("Your input is "+ input);
        switch (input){
            case 1 -> {
                System.out.println("You have selected one");
            }
           case 2 -> {
                System.out.println("You have selected two");
            }
            case 3 -> {
                System.out.println("You have selected three");
            }
            default -> {
                System.out.println("This option is not available");
            }
        }

        Random random = new Random();
        for ( int val = 0; val < 10; val++) {
            System.out.println(random.nextInt(1,7));
        }

    }

}