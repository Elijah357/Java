package Basics;

import java.util.Arrays;

public class Array {
    public static void main(String[] args) {
        String [] students = new String[10];
        students[0] = "Trust";
        students[1] = "Tolu";
        System.out.println(students[0]);
        System.out.println(students[3]);




        int [][] numbers = new int[2][2];
        numbers [0][0] = 1;
        numbers [0][1] = 2;
        numbers [1][0] = 3;
        numbers [1][1] = 4;
        System.out.println("Two dimensional array");
        System.out.println(Arrays.deepToString(numbers));


        Integer [] height = {7, 9, 8, 6};
        System.out.println("----------------");
        System.out.println(height[1]);
        System.out.println("**********************");


        Integer[][] ages = {{3,4},{2,3}};
        System.out.println(ages[1][0]);

    }

}
