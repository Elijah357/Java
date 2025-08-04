package exception;

public class ExceptionDemo {

    public static void exceptionOne(){
        try {
            int result = 4 / 0;
        }
        catch (ArithmeticException arithmeticException){
        }
    }

    public static void main(String[] args) {
        ExceptionDemo.exceptionOne();
    }
}
