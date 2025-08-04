package Project;

import java.util.List;

public class Wildcarddemo {
    public void processNumber(List<? extends Number> numbers) {
        for (Number number : numbers) {
            System.out.println(number);
        }
    }

    public void addNumbers (List<? super Integer> numbers){
        numbers.add(5);
        numbers.add(10);
    }


    public static void main(String[] args) {
        Wildcarddemo wildcarddemo = new Wildcarddemo();
    }

}