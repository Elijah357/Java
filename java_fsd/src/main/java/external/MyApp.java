package external;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Scanner;

public class MyApp {
    static int y;
    static int z;
    static int result;

    private static final Logger logger = LogManager.getLogger(MyApp.class);
    static Scanner scanner = new Scanner(System.in);

    public static void division() {

        System.out.println("Input your firstNumber");
        y = scanner.nextInt();
        System.out.println("Input your second number");
        z = scanner.nextInt();
        try {
            result = y / z;
        } catch (ArithmeticException e) {
            logger.error("An error occurred {}", e.getMessage());
        }
        System.out.println("Result :" + result);
    }






    public static void main(String[] args) {
        logger.info("Application Started");
        division();
        logger.info("Application finished");
    }
    }
