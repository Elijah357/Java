package Basics;
public class Simple {
    public static void main(String[] args) {
           int sum = 0;
           int count = 0;

        for (int i = 1; i < 20; i++){
            int result = i;

            System.out.println();

            if ( result % 3 == 0){
                sum += result;
                count++;
           }
        }
        System.out.println("Sum of multiples of 3 = " + sum);
         System.out.println("Count of multiples of 3 = " + count);
    }

}
