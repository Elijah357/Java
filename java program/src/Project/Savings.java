package Project;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Savings implements Operations {
    Scanner scanner = new Scanner(System.in);
    Random random = new Random();


    private double balance = 0.0;
    private double transactAmount;
    double transactionAmount = 0.0;
    float amount;
    String accountnumber;
    private List<String> transactHistory;
    boolean isLoop = true;




    @Override
    public void bankAccount() {

    }
    public static String getCurrentTime () {
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = currentDateTime.format(formatter);
        return formattedDate;
    }


    @Override
    public void deposit() {
        this.transactHistory = new ArrayList<>();
        System.out.println("Enter the deposit Amount");
        amount = scanner.nextFloat();
        System.out.println("You have Successfully deposited  $" + amount);
        balance += amount;
        String transactionHistoryDetail = "Deposited $ " + amount + " on " + getCurrentTime();
        transactHistory.add(transactionHistoryDetail);
        checkBalance();
    }

    @Override
    public void withdraw() {
        System.out.println("Enter your withdrawal amount :   ");
        amount = scanner.nextFloat();
        if (balance - amount >= 0) {
            balance -= amount;
            String transactionHistoryDetail = "Withdrawn: $ " + amount + " on " + getCurrentTime();
            transactHistory.add(transactionHistoryDetail);
        } else {
            System.out.println("insufficient funds!!!!");
        }
        checkBalance();
    }

    @Override
    public void transfer() {
        while (true) {
            System.out.println("Enter the targeted account number : ");
            accountnumber = scanner.next();
            if (accountnumber.length() != 9) {
                System.out.println("Invalid input!!!   Account number must be 9 digits");
            } else {
                break;
            }
        }
        System.out.println("Enter your the desired amount");
        amount = scanner.nextFloat();
        transactionAmount = amount;
        if (balance - amount >= 0) {
            balance -= amount;
            String transactionHistoryDetail = "Transferred:  $ " + amount + " to " + accountnumber +
                    " on " + getCurrentTime();
            transactHistory.add(transactionHistoryDetail);
            System.out.println("Successfully Transferred  $" + amount + " to " + accountnumber);
        }
        else {
            System.out.println("insufficient funds!!!!!.");

        }
        checkBalance();

    }

    public void checkBalance () {
        System.out.println("Your balance is  " + balance);
    }


    @Override
    public void transactHistory() {
        if (transactHistory.isEmpty()) {
            System.out.println("No transaction");
        }
        else {
            System.out.println("Transaction History");
            for (String transaction  : transactHistory) {
                System.out.println(transaction);
            }
        }


    }
    public void create () {
        String firstname;
        String lastname;
        String Birth;
        int randomNumber = 2000000000 + random.nextInt(900000000);
        int randonNumber1 = 100000000 + random.nextInt(500000000);

        while (true) {
            System.out.println("Account Holder First Name");
            firstname = scanner.nextLine();
            if (firstname.matches("[a-zA-Z]+")){
                break;
            }
            else {
                System.out.println("Invalid input!! First name should contain letters");
            }
        }

        while (true) {
            System.out.println("Input your Last name ");
            lastname = scanner.nextLine();
            if (lastname.matches("[a-zA-Z]+")){
                break;
            }
            else {
                System.out.println("Invalid input!! Last name should contain letters");
            }
        }
        while (true) {
            System.out.println("Whats your date of Birth");
            System.out.println("Date of birth in this order :  MM/DD/YY");
            Birth = scanner.nextLine();
            if (Birth.length() !=6 ) {
                System.out.println("Invalid input!!!! try Again");
            }
            else {
                break;
            }
        }
        while (true) {
            System.out.println("Are these your details???");
            System.out.println("First Name   : " + firstname);
            System.out.println("Last Name   : " + lastname);
            System.out.println("Date of Birth  : " +Birth);
            System.out.println("yes / no ");
            String confirmation = scanner.nextLine();
            if (confirmation.equalsIgnoreCase("yes")){
                System.out.println("You have successfully created your account");
                System.out.println("This are your details");
                System.out.println("First name : " + firstname);
                System.out.println("Last name : " + lastname);
                System.out.println("Date of Birth : " + Birth);
                System.out.println("Bank Verification Number : " + randonNumber1);
                System.out.println("Account number : " + randomNumber);
                break;
            }
            else if (confirmation.equalsIgnoreCase("no")){
                create();
                return;
            }
            else {
                System.out.println("Invalid input try again");
            }
        }


    }
    public void login () {
        String firstname;
        String lastname;
        String input;
        String Banknumber;
        while (true) {
            System.out.println("Account Holder Firstname");
            firstname = scanner.nextLine();
            if (firstname.matches("[a-zA-Z]+")){
                break;
            }
            else {
                System.out.println("Invalid input!! First name should contain letters");
            }

        }
        while (true){
            System.out.println("Account Holder last name ");
            lastname = scanner.nextLine();
            if (lastname.matches("[a-zA-Z]+")){
                break;
            }
            else {
                System.out.println("Invalid input!! Lastname should contain letters");
            }
        }

        while (true) {
            System.out.println("Input your Account number");
            input = scanner.next();
            if (input.length() != 9) {
                System.out.println("Invalid input!!!   Account number must be 9 digits");
            }
            else {
                break;
            }
        }
        while (true) {
            System.out.println("Input your bank verification number");
            Banknumber = scanner.next();
            if (Banknumber.length() != 9 ) {
                System.out.println("Invalid input!!!   Bank Verification number must be 9 digits");
            }
            else {
                break;
            }
        }
        while (true) {
            System.out.println("Are these details correct");
            System.out.println("First Name  : " + firstname);
            System.out.println("Last Name  : " + lastname);
            System.out.println("Account Number : " + input);
            System.out.println("Bank Verification Number : " + Banknumber);
            System.out.println("yes / no ");
            String confirmation = scanner.nextLine();
            if (confirmation.equalsIgnoreCase("yes")) {
                System.out.println("Succesfully login");
                break;
            }
            if (confirmation.equalsIgnoreCase("no")) {
                System.out.println("Lets try again");
               login();
            }
        }

    }




}



