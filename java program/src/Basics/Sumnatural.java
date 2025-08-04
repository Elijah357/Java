package Basics;

import java.util.Scanner;

public class Sumnatural {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input your number");
        int num = scanner.nextInt();
        int sum = 0;

        for (int i = 0; i <= num; i++) {
            sum += i;
        }
        System.out.println("The sum of the natural number " + num +  " is " + sum);
    }

}
