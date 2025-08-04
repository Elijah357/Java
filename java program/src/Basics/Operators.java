package Basics;

public class Operators {
    int firstnumber = 5;
    int secondnumber = 10;

    void arithmetic(int firstnumber, int secondnumber){
        int result = firstnumber + secondnumber;
        System.out.println("Add " + result);

        result = firstnumber - secondnumber;
        System.out.println("Sub " + result);

        result = firstnumber / secondnumber;
        System.out.println("Div " + result);

        result = firstnumber * secondnumber;
        System.out.println("Mul " + result);
    }
    void comparison() {
       int age = 17;
       if (age < 18) {
          System.out.println("you are not eligible to vote");
       }
       else {
           System.out.println("you are eligible to vote");
       }

    }
    void logical (){
        int age = 7;
        String country = "ng";
        if (age> 18 && country == "ng"){
            System.out.println("he or she is greater than 18 and is a nigerian");
        }
        else {
            System.out.println("he or she is probably not a nigerian");
        }
    }

    void ifDemo(){
        int option = 0;
        if (option == 0){
            System.out.println("Buy Airtime");
        }
        else if ( option == 1){
            System.out.println("Buy Data");
        }
        else {
            System.out.println("Show balance");
        }



    }

    void arithmeticAssignment(){
        int a = 5;
        int b = 2;
        int x = a+=b;
        int y = a-=b;
        int p = a*=b;
        System.out.println("print out b : " + x);
        System.out.println("print out i : " + y);
        System.out.println("print out e :" + p);
    }
    void increment(){
        int number = 7;
        System.out.println(number++);
        System.out.println(number);
    }

    void decrement(){

    }

    public static void main(String[] args) {
        Operators operators = new Operators();
        // System.out.println("----Arithmetic Operators----");
        //operators.arithmetic();
        //operators.comparison();
        //operators.logical
        //operators.ifDemo();
        //operators.arithmeticAssignment();
        operators.increment();
    }
}
