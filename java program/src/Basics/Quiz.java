package Basics;

import java.util.Scanner;

public class Quiz {

    public int askQuestion(String questions, String[] options, String correctAnswer){
        System.out.println(questions);
        for (int i = 0; i < 3; i++){
            System.out.println((char) ('A'  + i)  + " : " + options[i]);
        }


        Scanner scanner = new Scanner(System.in);
        System.out.println("----input your answer-----");
        String answer = scanner.next();


        if (answer.toUpperCase().equals(correctAnswer)){
            System.out.println("Correct");
            return 1;
        }
        else {
            System.out.println("Wrong");
            return 0;
        }
    }

    public static void main(String[] args) {
        String questions[] = {"Who is the founder of java?",
                "Who is the founder of python?",
                "Who is the founder of Php?",
        };
        String [][] options = {
                {"John mike", "Jerry Tom","James Gosling"},
                {"Tom", "Rossum Van","Jerry"},
                {"Rasmus Lerdorf", "Jerry","James Gosling"},
        };

        String [] answers = {"C", "B", "A"};

        System.out.println("******Welcome to quiz club*******");
        Quiz quiz = new Quiz();
        int score = 0;


        for (int i = 0; i < 3; i++){
           score += quiz.askQuestion(questions[i], options[i], answers[i]);
        }
        System.out.println("your total score is " + score + "/"  + questions.length);



    }
}
