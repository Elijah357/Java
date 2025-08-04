package OOP;

public class Calculator {

     private int Secretcode = 29284;
    // method overloading
    void multiply (int a,int b) {

        System.out.println(a*b);
    }
    void multiply (int a, int b, int c){

        System.out.println(a*b*c);
    }
    void multiply (int a, int b, int c, int d){

        System.out.println(a*b*c*d);
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.multiply(2,3);
        calculator.multiply(2,3,4);
        calculator.multiply(2,3,4,5);
    }


}
