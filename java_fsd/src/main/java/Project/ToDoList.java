package Project;

import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {
    private ArrayList<String> tasks;
    static Scanner scanner = new Scanner(System.in);


    public ToDoList(){
        tasks = new ArrayList<>();
    }

    public void addTask (String task) {
        tasks.add(task);
        System.out.println("Your task has been Added successfully");
    }

    public void removeTask (Scanner scanner){
        while (true) {
            System.out.println("Enter the task number to remove");
            int taskNumber = scanner.nextInt();
            int index = taskNumber - 1;
            if (index >= 0 && index < tasks.size()){
                String removedTask = tasks.remove(index);
                System.out.println(removedTask + " Removed successfully ");
                break;
            }
            else {
                System.out.println("Invalid task number");
            }
        }

    }



    public void viewTask () {
        if (tasks.isEmpty()) {
            System.out.println("There is no to do List");
        }
        else {
            System.out.println("Your tasks");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + " ." + tasks.get(i));
            }
        }
    }

    public static void main(String[] args) {
        ToDoList toDoList = new ToDoList();


        while (true) {
            System.out.println("\n To-Do List Menu");
            System.out.println("1. Add a new task");
            System.out.println("2. Remove a task");
            System.out.println("3. View all tasks");
            System.out.println("4. Exit ");
            System.out.println("Choose an option");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter the task");
                    String task = scanner.nextLine();
                    toDoList.addTask(task);
                    break;

                case 2:
                    toDoList.removeTask(scanner);
                    break;

                case 3:
                    toDoList.viewTask();
                    break;

                case 4:
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option please try again");
            }
        }
    }
}
