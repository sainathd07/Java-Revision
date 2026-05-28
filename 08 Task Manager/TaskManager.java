import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class TaskManager {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        List<String> todos = new ArrayList<>();
        
        while(true){
            // Printing the choices on to the screen
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Remove Task");
            System.out.println("4. Exit");

            // Taking in the user's choice
            System.out.println("Choose:");
            if (!scanner.hasNextInt()) {
                System.out.println("Goodbye!");
                break; 
            } // <-- FIXED: Added missing closing brace here

            Integer option = scanner.nextInt();
            scanner.nextLine();

            if(option == 1) {
                // Take the todo from the user
                System.out.println("Enter Task:");
                String task = scanner.nextLine();
                
                // add the task to the todos list
                todos.add(task);

                // Greet with successful message
                System.out.println("Successfully added the task ✅");
                
            } else if(option == 2){
                // print the todos on to the screen
                if (todos.isEmpty()) {
                    System.out.println("Your task list is empty.");
                } else {
                    System.out.println("Your Tasks: " + todos);
                }
                
            } else if (option == 3){
                // print the todos on to the screen
                if (todos.isEmpty()) {
                    System.out.println("No tasks to remove.");
                    continue;
                }
                
                System.out.println("Your Tasks: " + todos);
                System.out.println("Enter the task # you want to remove:");

                if (scanner.hasNextInt()) {
                    int taskNumber = scanner.nextInt();
                    scanner.nextLine(); // Clear newline

                    //remove the task using the taskNumber as the index
                    if (taskNumber >= 0 && taskNumber < todos.size()) {
                        todos.remove(taskNumber);
                        System.out.println("Task removed successfully.");
                    } else {
                        System.out.println("Invalid task number.");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a valid number.");
                    scanner.nextLine(); // Clear out the invalid input string
                } // <-- FIXED: Added missing closing braces for option 3 logic
                
            } else if(option == 4){
                System.out.println("Thank you for using the program");
                break;
            } else {
                System.out.println("Invalid input, please enter again");
            }
        } // <-- FIXED: Correct loop boundaries
        
        // closing the scanner
        scanner.close();
    }
}