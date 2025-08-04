package Project;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Factoryy implements Operations {
    Scanner scanner = new Scanner(System.in);

    Savings savings = new Savings();
    Current current = new Current();
    boolean isLoop = true;


    static class invalidAccounttypeException extends Exception {
        public invalidAccounttypeException(String message){
            super(message);
        }
    }


    @Override
    public void deposit() {
    }

    @Override
    public void withdraw() {
    }

    @Override
    public void transfer() {

    }

    @Override
    public void checkBalance() {

    }

    @Override
    public void transactHistory() {

    }

    public void checking(int a, int b) {
            while (isLoop) {
                System.out.println("Menu");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Transfer");
                System.out.println("4. Check Balance");
                System.out.println("5. Transaction History");
                System.out.println("6. Exit");
                Scanner scanner = new Scanner(System.in);
                try {
                    int input = scanner.nextInt();
                    scanner.nextLine();
                    switch (input) {
                        case 1 -> {
                            savings.deposit();
                        }
                        case 2 -> {
                            savings.withdraw();
                        }
                        case 3 -> {
                            savings.transfer();
                        }
                        case 4 -> {
                            savings.checkBalance();
                        }
                        case 5 -> {
                            savings.transactHistory();
                        }
                        case 6 -> {
                            isLoop = false;
                            return;
                        }

                        default -> {
                            System.out.println("Invalid input!!! Pls input a number between 1 and 6");
                            continue;
                        }
                    }
                }catch (InputMismatchException e){
                    System.out.println("Invalid input!!! pls input a number from 1 to 6");
                    scanner.nextLine();
                } catch (java.lang.IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                if (isLoop) {
                    System.out.println("Do you wanna perform another operation?    yes   /   no");

                    String response;
                    while (true) {
                        response = scanner.nextLine();
                        if (response.equalsIgnoreCase("yes")) {
                            break;
                        }
                        else if (response.equalsIgnoreCase("no")) {
                            System.out.println("Thank you for using Labbs Mobile Bank");
                            isLoop = false;
                            return;
                        } else {
                            System.out.println("Invalid Response !!!!    input yes  or  no");
                        }
                    }
                }
            }
    }


    public void checking(int a, int b, int c) {
        while (isLoop) {
            System.out.println("Menu");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. OverDraft");
            System.out.println("7. Exit");
            Scanner scanner = new Scanner(System.in);
            try {
                int input = scanner.nextInt();
                scanner.nextLine();
                switch (input) {
                    case 1 -> {
                        current.deposit();
                    }
                    case 2 -> {
                        current.withdraw();
                    }
                    case 3 -> {
                        current.transfer();
                    }
                    case 4 -> {
                        current.checkBalance();
                    }
                    case 5 -> {
                        current.transactHistory();
                    }
                    case 6 -> {
                        current.overDraft();
                    }
                    case 7 -> {
                        System.out.println("Thank you for using Labbs bank");
                        isLoop = false;
                        return;
                    }
                    default -> {
                        System.out.println("Invalid input!!! Pls input a number between 1 and 6");
                        continue;
                    }
                }
            }catch (InputMismatchException e) {
                System.out.println("Invalid input!!!. Please input a number from 1 to 6");
                scanner.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

            if (isLoop) {

                System.out.println("Do you wanna perform another operation?    yes   /   no");
                String Response;
                while (true) {
                    Response = scanner.nextLine();
                    if (Response.equalsIgnoreCase("yes")) {
                        break;
                    }
                    else if (Response.equalsIgnoreCase("no")) {
                        System.out.println("Thank you for using Labbs Mobile Bank");
                        isLoop = false;
                        return;
                    } else {
                        System.out.println("Invalid Response !!!!    input yes  or  no");
                    }
                }
            }
        }
    }

    public void bankAccount (){
        System.out.println("---WELCOME TO MALONE  BANKING ---");

        while (isLoop){
            System.out.println("1. Sign Up for an Account");
            System.out.println("2. Login to an Existing Account");
            System.out.println("3.Exit");
            System.out.println("Please Enter your choice");
            try {
                int Response = scanner.nextInt();
                scanner.nextLine();
            switch (Response) {
                case 1 -> {
                    boolean validAccounttype = true;
                    while (validAccounttype ) {
                        System.out.println("Savings /  Current");
                        String input = scanner.nextLine();
                        try {
                            if (!input.equalsIgnoreCase("Savings") && !input.equalsIgnoreCase("Current")) {
                                throw new invalidAccounttypeException("Invalid input!!! please Choose Savings or Current");
                            }
                            if (input.equalsIgnoreCase("Savings")) {
                                savings.create();
                                checking(1,2);

                            } else if (input.equalsIgnoreCase("Current")) {
                                current.create();
                                checking(1,2,3);
                                return;
                            }
                            validAccounttype = false;
                        }catch (invalidAccounttypeException e) {
                            System.out.println(e.getMessage());
                        }
                    }


                }
                case 2 -> {
                    System.out.println("Savings /  Current");
                    String input = scanner.nextLine();
                    try {
                        if (!input.equalsIgnoreCase("Savings") && !input.equalsIgnoreCase("Current")) {
                            throw new invalidAccounttypeException("Invalid input!!! please Choose Savings or Current");
                        }
                        if (input.equalsIgnoreCase("Savings")) {
                            savings.login();
                            checking(1,2);
                        } else if (input.equalsIgnoreCase("Current")) {
                            current.login();
                            checking(1,2,3);
                        }
                    }catch (invalidAccounttypeException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 3 -> {
                    System.out.println("Thank you for using Lago Bank");
                    isLoop = false;
                    return;
                }
                default -> {
                    System.out.println("Invalid input try again!!!! Pls input a number between 1 and 3");
                }
            }
            }
            catch(InputMismatchException  inputMismatchException){
                System.out.println("Invalid input!!! Please input a number");
                scanner.nextLine();
            }
        }

    }

}
