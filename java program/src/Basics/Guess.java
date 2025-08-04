package Basics;

import java.lang.reflect.GenericDeclaration;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Guess {

    Scanner scanner = new Scanner(System.in);
    boolean isLoop = true;

    int acceptInput(){
        int input = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println(" Input your guessed number  :");

        try{
             input = scanner.nextInt();
        }
        catch(InputMismatchException  inputMismatchException){
            System.out.println("error message : " + inputMismatchException.getMessage());
        }

        System.out.println("succesfully accepted valid input from user");
        return  input;
    }
    int generateRandomNumber(int start, int end ){
        Random random = new Random();
        int randomnumber = random.nextInt(start, end +1);
        return randomnumber;
    }
    void checking (){
        int generatedNumber = generateRandomNumber(1,10);
        while (isLoop) {
            int userinput = acceptInput();
            if (generatedNumber == userinput) {
                System.out.println("congrat!!! you've successfully guessed the number");
                System.out.println("Do you want to keep playing?  (1 = yes / 2 = no);");
                int Response = scanner.nextInt();
                switch (Response) {
                    case 1 ->{
                        break;
                    }
                    case 2-> {
                        System.out.println("Thank you for playing");
                        isLoop = false;
                        break;
                    }
                    default -> {
                        System.out.println("invalid input. please enter 1 or 2");
                    }
                }
            }

            else {
                if (userinput > generatedNumber) {
                    System.out.println("Oops!!! the number is too high. try again ");
                }
                else {
                    System.out.println("Oops!!! the number is too low. try again ");
                }


            }

        }
    }



    public static void main(String[] args) {
        Guess guess = new Guess();
        guess.checking();
    }
}
