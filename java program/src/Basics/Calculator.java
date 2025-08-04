package Basics;

import java.util.Scanner;

public class Calculator {



    int result;
    boolean isLoop = true;

    void calculation() {
        System.out.println("--------Welcome to CSI calculator-------");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose an Operation");
        System.out.println("1. Addition");

        System.out.println("2. Subtraction");

        System.out.println("3. Multiplication");

        System.out.println("4. Division");

        System.out.println("5. Modulos");

        System.out.println("6. Exit");

        int input = scanner.nextInt();

        if (input == 6) {
            isLoop = false;
            System.out.println("Thank you for using CSI calculator");
        }

        while (isLoop){
            System.out.println("input your first number");
            int x = scanner.nextInt();

            System.out.println("input your second number");
            int y = scanner.nextInt();


            switch (input) {
                case 1 -> {
                    result = x + y;
                    break;
                }
                case 2 -> {
                    result = x - y;
                    break;
                }
                case 3 -> {
                    result = x * y;
                    break;
                }
                case 4 -> {
                    result = x / y;
                    break;
                }
                case 5 -> {
                    result = x % y;
                    break;
                }
                default -> {
                    System.out.println("Wrong input!!!! try again");
                }
            }
            System.out.println("Result : " + result);

            System.out.println("Do you want to perform another operation?  (1 = yes / 2 = no);");
            int Response = scanner.nextInt();
            switch (Response) {
                case 1 -> {
                    break;
                }
                case 2 -> {
                    System.out.println("Thank you for CSI calculator ");
                    isLoop = false;
                    break;
                }
            }
        }




    }

    public static void main(String[] args) {
        Calculator operation = new Calculator();
        operation.calculation();
    }

}

